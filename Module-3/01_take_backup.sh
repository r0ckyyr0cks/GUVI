#!usr/bin/env bash
set -euo pipefail

SRC_DIR="/home/ec2-user/data"
BACKUP_DIR="/home/ec2-user/backups"
DATE=$(date+%F)

mkdir -p "BACKUP_DIR"

tar -czf"$BACKUP_DIR/data_backup_$DATE.tar.gz" "$SRC_DIR"

echo "Backup completed: data_backup_$DATE.tar.gz"
