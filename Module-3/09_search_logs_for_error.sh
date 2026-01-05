#!/bin/bash

#Define log levels (error codes)
LOG_LEVELS=("ERROR" "FATAL" "CRITICAL" "WARNING")

#Loop through each log file
for log in /var/log/*.log
do
	echo "Processing $log"
	
	#Loop through each log level
	for level in "${LOG_LEVELS[@]}"
	do
		if grep -q "$level" "$log"; then
			echo " Found $level in $log"
		fi
	done
done
