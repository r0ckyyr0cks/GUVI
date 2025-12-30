#!/bin/bash

URL="https://guvi.in"

# Get HTTP status code
HTTP_CODE=$(curl -o /dev/null -s -w "%{http_code}" "$URL")

echo "HTTP Status Code: $HTTP_CODE"

# Check success or failure
if [ "$HTTP_CODE" -ge 200 ] && [ "$HTTP_CODE" -lt 300 ]; then
    echo "Success: Website is reachable."
else
    echo "Failure: Website is not reachable or returned an error."
fi

