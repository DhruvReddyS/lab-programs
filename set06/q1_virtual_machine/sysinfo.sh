#!/bin/bash
# Run this INSIDE the virtual machine to show its system details

echo "===== Hostname ====="
hostname

echo "===== Operating System ====="
cat /etc/os-release | grep PRETTY_NAME
uname -r

echo "===== CPU ====="
lscpu | grep -E "Model name|^CPU\(s\)|Architecture"

echo "===== Memory ====="
free -h

echo "===== Disk ====="
df -h /

echo "===== IP Address ====="
hostname -I
