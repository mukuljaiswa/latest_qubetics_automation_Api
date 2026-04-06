#!/bin/bash

echo "=========================================="
echo "   Qubetics API Automation Script"
echo "=========================================="

echo "1. Loading environment variables from .env..."
if [ -f .env ]; then
  export $(grep -v '^#' .env | xargs)
  echo "✔ Environment loaded successfully."
else
  echo "✖ No .env file found. Proceeding without env overrides."
fi

echo ""
echo "2. Starting Maven test execution execution..."
mvn clean test

echo ""
echo "3. Executing post-test reporting and notifications..."
./post_test_report.sh

echo "=========================================="
echo "   Execution Flow Complete!"
echo "=========================================="
