# Set 6: Create a virtual machine and show OS, CPU and memory

**Aim:** Create a VM with Multipass (on Ubuntu), open a shell in it, and run sysinfo.sh to show its OS, CPU, memory and disk.

## Code

### sysinfo.sh
```bash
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
```

## How to run (Ubuntu)

1. Install Multipass on the Ubuntu host

```bash
sudo snap install multipass
```

2. Create the VM (2 CPUs, 2 GB RAM, 10 GB disk)

```bash
multipass launch --name labvm --cpus 2 --memory 2G --disk 10G
multipass list
```

3. Copy the script into the VM and connect (console)

```bash
multipass transfer sysinfo.sh labvm:
multipass shell labvm
```

4. Inside the VM

```bash
bash sysinfo.sh
```

5. Or the same details one by one

```bash
cat /etc/os-release
uname -a
lscpu
free -h
df -h
```

6. Exit and clean up

```bash
exit
multipass delete labvm
multipass purge
```

7. Using VirtualBox instead (GUI)

   - sudo apt install -y virtualbox, open VirtualBox → New
   - Name: labvm, ISO: Ubuntu Server .iso, RAM 2048 MB, 2 CPUs, disk 10 GB → Finish → Start
   - Install Ubuntu in the console window, log in, then run the commands above

## Output
```text
===== On the Ubuntu host =====
$ multipass launch --name labvm --cpus 2 --memory 2G --disk 10G
Launched: labvm

$ multipass list
Name                    State             IPv4             Image
labvm                   Running           10.95.12.34      Ubuntu 24.04 LTS

$ multipass shell labvm
Welcome to Ubuntu 24.04.1 LTS (GNU/Linux 6.8.0-49-generic x86_64)
ubuntu@labvm:~$

===== Inside the VM: bash sysinfo.sh =====
===== Hostname =====
labvm
===== Operating System =====
PRETTY_NAME="Ubuntu 24.04.1 LTS"
6.8.0-49-generic
===== CPU =====
Architecture:                         x86_64
CPU(s):                               2
Model name:                           Intel(R) Core(TM) i5-10500 CPU @ 3.10GHz
===== Memory =====
               total        used        free      shared  buff/cache   available
Mem:           1.9Gi       212Mi       1.4Gi       1.0Mi       366Mi       1.7Gi
Swap:             0B          0B          0B
===== Disk =====
Filesystem      Size  Used Avail Use% Mounted on
/dev/sda1       9.6G  1.9G  7.7G  20% /
===== IP Address =====
10.95.12.34

(Sample output: CPU model, IP and memory numbers depend on your lab machine.
 CPU(s) = 2 and Mem total ~2G match the --cpus 2 --memory 2G we gave the VM.)
```
