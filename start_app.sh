#!/bin/bash
# Stop any existing java process (simple kill)
sudo pkill -f spring-web-demo || true

# Run the app in the background
# nohup allows it to keep running after you disconnect
nohup java -jar spring-web-demo-0.0.1-SNAPSHOT.jar > app.log 2>&1 &

echo "Application started in background. Logs are in app.log"
