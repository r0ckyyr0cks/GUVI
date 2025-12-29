#!/usr/bin/env bash

THRESHOLD=80
USAGE=$(df / | awk 'NR==2 {print $5}' | tr -d '%')

if (( USAGE >= THRESHOLD )); then
  echo "⚠️ WARNING: Disk usage is ${USAGE}%"
else
  echo "Disk usage is normal: ${USAGE}%"
fi
