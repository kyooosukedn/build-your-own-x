#!/bin/bash

echo "=========================================="
echo "Starting Frontend Server"
echo "=========================================="
echo ""

cd frontend

echo "Starting HTTP server..."
echo "Frontend will be available at: http://localhost:8000"
echo "Press Ctrl+C to stop"
echo ""

python3 -m http.server 8000
