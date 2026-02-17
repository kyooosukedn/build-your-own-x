# 🚀 Build Your Own Web Server in Go

A simple, educational HTTP web server built from scratch in Go, demonstrating core concepts of web development without using any external frameworks.

## 🎯 What You'll Learn

- How HTTP servers work under the hood
- Building a custom router with pattern matching
- Implementing middleware patterns
- Handling different HTTP methods (GET, POST, PUT, DELETE)
- URL parameter extraction
- Context-based request handling

## 🏗️ Architecture

The project consists of several key components:

### 1. **Router**
The router is responsible for matching incoming HTTP requests to the appropriate handler functions.

```go
type Router struct {
    routes      map[string]map[string]HandlerFunc
    middlewares []MiddlewareFunc
}
```

Features:
- Pattern matching for URL parameters (e.g., `/user/:id`)
- Support for multiple HTTP methods
- Middleware chain execution

### 2. **Context**
Provides a clean API for handling requests and responses:

```go
type Context struct {
    Request  *http.Request
    Response http.ResponseWriter
    Params   map[string]string
}
```

Methods:
- `Status(code int)` - Set HTTP status code
- `JSON(data)` - Send JSON response
- `Text(text)` - Send plain text response
- `HTML(html)` - Send HTML response

### 3. **Server**
Wraps the router and handles the TCP connection:

```go
type Server struct {
    router   *Router
    address  string
    listener net.Listener
}
```

### 4. **Middleware**
Middleware functions wrap handlers to add cross-cutting concerns:

- **LoggingMiddleware** - Logs all incoming requests
- **RecoveryMiddleware** - Recovers from panics and returns 500 errors

## 🚀 Quick Start

### Prerequisites
- Go 1.16 or higher

### Installation

1. Clone the repository:
```bash
git clone https://github.com/kyooosukedn/build-your-own-x.git
cd build-your-own-x/go-web-server
```

2. Run the server:
```bash
go run .
```

3. Open your browser and visit:
```
http://localhost:8080
```

## 📝 Usage Examples

### Basic Server Setup

```go
package main

import "log"

func main() {
    // Create a new server on port 8080
    server := NewServer(":8080")
    router := server.Router()

    // Add middleware
    router.Use(LoggingMiddleware())
    router.Use(RecoveryMiddleware())

    // Define routes
    router.GET("/", handleHome)
    router.GET("/hello", handleHello)
    
    // Start server
    log.Fatal(server.Start())
}
```

### Defining Handlers

```go
func handleHello(ctx *Context) {
    ctx.Status(200).JSON(map[string]string{
        "message": "Hello, World!",
    })
}
```

### URL Parameters

```go
router.GET("/user/:id", func(ctx *Context) {
    userID := ctx.Params["id"]
    ctx.JSON(map[string]string{
        "user_id": userID,
    })
})
```

### Custom Middleware

```go
func AuthMiddleware() MiddlewareFunc {
    return func(next HandlerFunc) HandlerFunc {
        return func(ctx *Context) {
            token := ctx.Request.Header.Get("Authorization")
            if token == "" {
                ctx.Status(401).JSON(map[string]string{
                    "error": "Unauthorized",
                })
                return
            }
            next(ctx)
        }
    }
}

// Use it
router.Use(AuthMiddleware())
```

## 🧪 Testing the Server

### Test Endpoints with curl

```bash
# Get home page
curl http://localhost:8080/

# Get JSON response
curl http://localhost:8080/hello

# Test URL parameters
curl http://localhost:8080/user/123

# Test POST request
curl -X POST http://localhost:8080/users

# Test panic recovery
curl http://localhost:8080/panic
```

## 🎓 Learning Path

### Key Concepts Demonstrated

1. **TCP Networking**: Using `net.Listen()` to create a TCP listener
2. **HTTP Protocol**: Implementing `http.Handler` interface
3. **Pattern Matching**: Custom URL pattern matching for dynamic routes
4. **Middleware Pattern**: Chain of responsibility pattern for cross-cutting concerns
5. **Context Pattern**: Providing a clean API for request/response handling

### Code Flow

1. Server starts listening on TCP port
2. Incoming request arrives
3. Router's `ServeHTTP` method is called
4. Router finds matching handler
5. Middleware chain is applied
6. Handler is executed
7. Response is sent back to client

## 🔧 How It Works

### Router Matching Algorithm

```go
func (r *Router) findHandler(method, path string) (HandlerFunc, map[string]string) {
    // 1. Check for exact match
    if handler, ok := handlers[path]; ok {
        return handler, nil
    }
    
    // 2. Check for pattern match (e.g., /user/:id)
    for pattern, handler := range handlers {
        if params := matchPath(pattern, path); params != nil {
            return handler, params
        }
    }
    
    return nil, nil
}
```

### Middleware Execution

Middleware is applied in reverse order to create a chain:

```go
for i := len(r.middlewares) - 1; i >= 0; i-- {
    handler = r.middlewares[i](handler)
}
```

This creates: `middleware1(middleware2(handler))` execution order.

## 🎨 Features

- ✅ Zero external dependencies (only standard library)
- ✅ Clean and idiomatic Go code
- ✅ Pattern-based routing with URL parameters
- ✅ Middleware support
- ✅ Multiple HTTP methods (GET, POST, PUT, DELETE)
- ✅ JSON and HTML responses
- ✅ Logging middleware
- ✅ Panic recovery middleware
- ✅ Extensible architecture

## 🚧 Limitations & Future Enhancements

This is an educational implementation. For production use, consider:

- Query parameter parsing
- Request body parsing (JSON, forms)
- Static file serving
- Template rendering
- Cookie and session management
- HTTPS/TLS support
- More sophisticated routing (regex patterns)
- Request/response validation
- Rate limiting
- CORS support

## 📚 Additional Resources

- [Go net/http documentation](https://pkg.go.dev/net/http)
- [Go net package](https://pkg.go.dev/net)
- [HTTP Protocol Basics](https://developer.mozilla.org/en-US/docs/Web/HTTP)

## 🤝 Contributing

Feel free to submit issues and enhancement requests!

## 📄 License

This project is open source and available under the MIT License.

## 🎯 Next Steps

After understanding this basic server, try:

1. Adding request body parsing for POST/PUT requests
2. Implementing query parameter support
3. Adding template rendering
4. Building a simple REST API
5. Adding authentication and authorization
6. Implementing WebSocket support

Happy coding! 🎉
