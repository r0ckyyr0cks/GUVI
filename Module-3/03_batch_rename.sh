#!/bin/bash

count=1

for file in *.txt; 
do
  mv "$file" "document_$count.txt"
  ((count++))
done

#How it works
#Loops over all .txt files
#Renames them sequentially