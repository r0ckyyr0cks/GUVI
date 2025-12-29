#!/usr/bin/env bash

Install cron
sudo yum install cronie -y      # Amazon Linux / RHEL
sudo systemctl start crond
sudo systemctl enable crond

#Edit cron jobs
crontab -e
