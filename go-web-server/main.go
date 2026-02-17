package main

import (
	"fmt"
	"log"
)

func main() {
	// Create a new server
	server := NewServer(":8080")
	router := server.Router()

	// Add middleware
	router.Use(LoggingMiddleware())
	router.Use(RecoveryMiddleware())

	// Define routes
	router.GET("/", handleHome)
	router.GET("/hello", handleHello)
	router.GET("/user/:id", handleUser)
	router.POST("/users", handleCreateUser)
	router.GET("/panic", handlePanic)

	// Start the server
	log.Println("Starting server on :8080")
	if err := server.Start(); err != nil {
		log.Fatal(err)
	}
}

func handleHome(ctx *Context) {
	ctx.HTML(`
<!DOCTYPE html>
<html>
<head>
    <title>Go Web Server</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        h1 { color: #00ADD8; }
        .endpoint { background: #f4f4f4; padding: 10px; margin: 10px 0; border-radius: 5px; }
        code { background: #e0e0e0; padding: 2px 5px; border-radius: 3px; }
    </style>
</head>
<body>
    <h1>🚀 Go Web Server - Built from Scratch</h1>
    <p>Welcome to a simple web server built from scratch in Go!</p>
    
    <h2>Available Endpoints:</h2>
    <div class="endpoint">
        <strong>GET /</strong> - This home page
    </div>
    <div class="endpoint">
        <strong>GET /hello</strong> - Simple hello message
    </div>
    <div class="endpoint">
        <strong>GET /user/:id</strong> - Get user by ID (e.g., <code>/user/123</code>)
    </div>
    <div class="endpoint">
        <strong>POST /users</strong> - Create a new user
    </div>
    <div class="endpoint">
        <strong>GET /panic</strong> - Test panic recovery middleware
    </div>
    
    <h2>Features:</h2>
    <ul>
        <li>✅ Custom HTTP router with pattern matching</li>
        <li>✅ URL parameters support (:id, :name, etc.)</li>
        <li>✅ Middleware support (logging, recovery)</li>
        <li>✅ JSON and HTML responses</li>
        <li>✅ Multiple HTTP methods (GET, POST, PUT, DELETE)</li>
        <li>✅ Built from scratch - no frameworks!</li>
    </ul>
</body>
</html>
	`)
}

func handleHello(ctx *Context) {
	ctx.Status(200).JSON(map[string]string{
		"message": "Hello from Go Web Server!",
		"status":  "success",
	})
}

func handleUser(ctx *Context) {
	userID := ctx.Params["id"]
	ctx.Status(200).JSON(map[string]string{
		"user_id": userID,
		"name":    fmt.Sprintf("User %s", userID),
		"email":   fmt.Sprintf("user%s@example.com", userID),
	})
}

func handleCreateUser(ctx *Context) {
	ctx.Status(201).JSON(map[string]string{
		"message": "User created successfully",
		"id":      "12345",
	})
}

func handlePanic(ctx *Context) {
	panic("This is a test panic!")
}
