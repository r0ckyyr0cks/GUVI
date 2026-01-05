#!/usr/bin/env bash

echo "1. Show Date"
echo "2. System Uptime"
echo "3. Logged-in Users"
read -p "Enter your choice: " choice

#case handles menu choices
case $choice in
  1)
    date
    ;;
  2)
    uptime
    ;;
  3)
    who
    ;;
  *)
    echo "Invalid option"
    ;;
esac
#executes different commands based on input