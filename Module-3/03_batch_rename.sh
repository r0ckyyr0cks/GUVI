#!/usr/bin/env bash

for file in *.txt; do
  mv "$file" "${file%.txt}.yml"
done
