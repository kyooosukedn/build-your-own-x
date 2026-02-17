package main

import (
	"encoding/json"
	"fmt"
	"log"
	"net"
	"net/http"
	"net/url"
	"strings"
	"time"
)

// Router handles routing for HTTP requests
type Router struct {
	routes      map[string]map[string]HandlerFunc
	middlewares []MiddlewareFunc
}

// HandlerFunc defines the handler function signature
type HandlerFunc func(*Context)

// MiddlewareFunc defines the middleware function signature
type MiddlewareFunc func(HandlerFunc) HandlerFunc

// Context provides request and response handling
type Context struct {
	Request    *http.Request
	Response   http.ResponseWriter
	Params     map[string]string
	statusCode int
}

// NewRouter creates a new Router instance
func NewRouter() *Router {
	return &Router{
		routes:      make(map[string]map[string]HandlerFunc),
		middlewares: make([]MiddlewareFunc, 0),
	}
}

// Use adds middleware to the router
func (r *Router) Use(middleware MiddlewareFunc) {
	r.middlewares = append(r.middlewares, middleware)
}

// GET registers a GET route
func (r *Router) GET(path string, handler HandlerFunc) {
	r.addRoute("GET", path, handler)
}

// POST registers a POST route
func (r *Router) POST(path string, handler HandlerFunc) {
	r.addRoute("POST", path, handler)
}

// PUT registers a PUT route
func (r *Router) PUT(path string, handler HandlerFunc) {
	r.addRoute("PUT", path, handler)
}

// DELETE registers a DELETE route
func (r *Router) DELETE(path string, handler HandlerFunc) {
	r.addRoute("DELETE", path, handler)
}

// addRoute adds a route to the router
func (r *Router) addRoute(method, path string, handler HandlerFunc) {
	if r.routes[method] == nil {
		r.routes[method] = make(map[string]HandlerFunc)
	}
	r.routes[method][path] = handler
}

// ServeHTTP implements the http.Handler interface
func (r *Router) ServeHTTP(w http.ResponseWriter, req *http.Request) {
	ctx := &Context{
		Request:    req,
		Response:   w,
		Params:     make(map[string]string),
		statusCode: http.StatusOK,
	}

	// Find the matching route
	handler, params := r.findHandler(req.Method, req.URL.Path)
	if handler == nil {
		ctx.Status(404).JSON(map[string]string{
			"error": "Not Found",
		})
		return
	}

	ctx.Params = params

	// Apply middlewares
	for i := len(r.middlewares) - 1; i >= 0; i-- {
		handler = r.middlewares[i](handler)
	}

	// Execute handler
	handler(ctx)
}

// findHandler finds a handler for the given method and path
func (r *Router) findHandler(method, path string) (HandlerFunc, map[string]string) {
	if handlers, ok := r.routes[method]; ok {
		// Check for exact match first
		if handler, ok := handlers[path]; ok {
			return handler, nil
		}

		// Check for pattern match (simple :param style)
		for pattern, handler := range handlers {
			if params := matchPath(pattern, path); params != nil {
				return handler, params
			}
		}
	}
	return nil, nil
}

// matchPath matches a path pattern with parameters
func matchPath(pattern, path string) map[string]string {
	patternParts := strings.Split(strings.Trim(pattern, "/"), "/")
	pathParts := strings.Split(strings.Trim(path, "/"), "/")

	if len(patternParts) != len(pathParts) {
		return nil
	}

	params := make(map[string]string)
	for i, part := range patternParts {
		if strings.HasPrefix(part, ":") {
			// URL-decode the parameter value
			decoded, err := url.PathUnescape(pathParts[i])
			if err != nil {
				decoded = pathParts[i]
			}
			params[part[1:]] = decoded
		} else if part != pathParts[i] {
			return nil
		}
	}

	return params
}

// Status sets the HTTP status code
func (c *Context) Status(code int) *Context {
	c.statusCode = code
	return c
}

// writeStatus writes the status code if not already written
func (c *Context) writeStatus() {
	if c.statusCode != 0 {
		c.Response.WriteHeader(c.statusCode)
		c.statusCode = 0
	}
}

// JSON sends a JSON response
func (c *Context) JSON(data map[string]string) {
	c.Response.Header().Set("Content-Type", "application/json")
	c.writeStatus()
	
	// Use encoding/json to properly escape and serialize
	if err := json.NewEncoder(c.Response).Encode(data); err != nil {
		log.Printf("Error encoding JSON: %v", err)
	}
}

// Text sends a plain text response
func (c *Context) Text(text string) {
	c.Response.Header().Set("Content-Type", "text/plain")
	c.writeStatus()
	fmt.Fprint(c.Response, text)
}

// HTML sends an HTML response
func (c *Context) HTML(html string) {
	c.Response.Header().Set("Content-Type", "text/html")
	c.writeStatus()
	fmt.Fprint(c.Response, html)
}

// Server represents the HTTP server
type Server struct {
	router   *Router
	address  string
	listener net.Listener
}

// NewServer creates a new Server instance
func NewServer(address string) *Server {
	return &Server{
		router:  NewRouter(),
		address: address,
	}
}

// Router returns the server's router
func (s *Server) Router() *Router {
	return s.router
}

// Start starts the HTTP server
func (s *Server) Start() error {
	listener, err := net.Listen("tcp", s.address)
	if err != nil {
		return fmt.Errorf("failed to start server: %w", err)
	}

	s.listener = listener
	log.Printf("Server listening on %s", s.address)

	return http.Serve(listener, s.router)
}

// Stop stops the HTTP server
func (s *Server) Stop() error {
	if s.listener != nil {
		return s.listener.Close()
	}
	return nil
}

// LoggingMiddleware logs HTTP requests
func LoggingMiddleware() MiddlewareFunc {
	return func(next HandlerFunc) HandlerFunc {
		return func(ctx *Context) {
			start := time.Now()
			log.Printf("[%s] %s", ctx.Request.Method, ctx.Request.URL.Path)
			next(ctx)
			log.Printf("Completed in %v", time.Since(start))
		}
	}
}

// RecoveryMiddleware recovers from panics
func RecoveryMiddleware() MiddlewareFunc {
	return func(next HandlerFunc) HandlerFunc {
		return func(ctx *Context) {
			defer func() {
				if err := recover(); err != nil {
					log.Printf("Panic recovered: %v", err)
					ctx.Status(500).JSON(map[string]string{
						"error": "Internal Server Error",
					})
				}
			}()
			next(ctx)
		}
	}
}
