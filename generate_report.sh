#!/bin/bash
set -e

echo "1. Cleaning and running tests..."
mvn clean test

echo "2. Generating standard Allure report..."
# Use the direct binary to generate report to a temporary folder
./.allure/allure-2.24.0/bin/allure generate allure-results -o target/allure-report-temp --clean

echo "3. Combining into a single HTML file..."
# Use python module to combine
# Output file will be target/complete-report.html
allure-combine target/allure-report-temp --dest target --auto-create-folders

echo "Renaming report for clarity..."
mv target/complete.html target/Qubetics_API_Report.html 2>/dev/null || true

echo "--------------------------------------------------------"
echo "SUCCESS! Report generated at:"
echo "target/Qubetics_API_Report.html"
echo "--------------------------------------------------------"
echo "You can open this file directly in any browser."
