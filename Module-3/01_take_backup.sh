#!/bin/bash

SRC_DIR="$home/ec2-user/data"
BACKUP_DIR="$home/ec2-user/backups"
DATE=$(date+%F)

mkdir -p "$BACKUP_DIR/$DATE"

cp -r "$SRC_DIR" "$BACKUP_DIR/$DATE"

echo "Backup completed on $DATE"

#date => gets current date
#mkdir -p => creates folder if it doesn't exist
#cp -r => copies directories recursively

#Real-world use
#Daily backups using cron jobs
#Protecting important files