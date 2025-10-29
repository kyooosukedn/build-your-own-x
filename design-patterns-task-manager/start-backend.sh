#!/bin/bash

echo "=========================================="
echo "Starting Design Patterns Task Manager"
echo "=========================================="
echo ""

cd backend

echo "Building the application..."
mvn clean install -DskipTests

echo ""
echo "Starting Spring Boot application..."
echo "Backend will be available at: http://localhost:8080"
echo "Press Ctrl+C to stop"
echo ""

mvn spring-boot:run
