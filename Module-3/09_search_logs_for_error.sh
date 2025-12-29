#!/usr/bin/env bash

LOG_DIR="/var/log"

grep -R -i -E "ERROR|FATAL|CRITICAL|WARNING" "$LOG_DIR"
