#!/bin/bash

#How it works
#df  => disk usage
#/   => specifies the root file system
#awk => sed removes %

THRESHOLD=80
USAGE=$(df / | tail -1 | awk '{print $5}' | sed 's/%//')

if [ "$USAGE -gt "$THRESHOLD" ]
then
  echo "⚠️ WARNING: Disk usage is above $THRESHOLD"
else
  echo "Disk usage is normal"
fi

