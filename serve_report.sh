#!/bin/bash
# Serve Allure Report locally using Python
# This is necessary because Chrome/Firefox block local AJAX requests (Loading... stuck)

PORT=4040
REPORT_DIR="target/allure-report-standalone"

if [ ! -d "$REPORT_DIR" ]; then
    echo "Report not found! Run ./generate_report.sh first."
    exit 1
fi

echo "Starting local report server at http://localhost:$PORT"
echo "Press Ctrl+C to stop."

# Open URL in background after a short delay (optional, works on some systems)
(sleep 2 && xdg-open "http://localhost:$PORT" 2>/dev/null) &

# Start Python server
cd "$REPORT_DIR"
python3 -m http.server $PORT
