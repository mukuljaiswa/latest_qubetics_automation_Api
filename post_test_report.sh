#!/bin/bash
# Report Generation Script called by Maven
echo "--------------------------------------------------------"
echo "Generating Single-File Allure Report..."

# Generate standard report
./.allure/allure-2.24.0/bin/allure generate allure-results -o target/allure-report-temp --clean

# Combine into single file using python allure-combine
allure-combine target/allure-report-temp --dest target --auto-create-folders

# Rename for clarity
mv target/complete.html target/Qubetics_API_Report.html 2>/dev/null || true

echo "Report generated at: target/Qubetics_API_Report.html"

echo "--------------------------------------------------------"
echo "Sending Email Report..."

# Export Email Credentials
export EMAIL_SENDER="qa.antier@antiersolutions.com"
export EMAIL_PASSWORD="hfyeapdjmbkccqst"
#export EMAIL_RECIPIENTS="mukul.jaiswal@antiersolutions.com,sharma.sahil@antiersolutions.com"
export EMAIL_RECIPIENTS="mukul.jaiswal@antiersolutions.com"


# Run Python Email Script
python3 send_email.py

echo "--------------------------------------------------------"

