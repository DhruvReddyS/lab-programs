# Set 6: Create a virtual machine and show OS, CPU and memory

**Aim:** Create a VM with Multipass (on Ubuntu), open a shell in it, and run sysinfo.sh to show its OS, CPU, memory and disk.

> **Shortcut:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set06/q1_virtual_machine` gives you all the files ready.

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

1. Open a terminal (Ctrl+Alt+T), make a folder for this program and go into it

```bash
mkdir set06_q1
cd set06_q1
```

2. Create each file with the EXACT same name and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi sysinfo.sh
```

3. Install Multipass on the Ubuntu host

```bash
sudo snap install multipass
```

4. Create the VM (2 CPUs, 2 GB RAM, 10 GB disk)

```bash
multipass launch --name labvm --cpus 2 --memory 2G --disk 10G
multipass list
```

5. Copy the script into the VM and connect (console)

```bash
multipass transfer sysinfo.sh labvm:
multipass shell labvm
```

6. Inside the VM

```bash
bash sysinfo.sh
```

7. Or the same details one by one

```bash
cat /etc/os-release
uname -a
lscpu
free -h
df -h
```

8. Exit and clean up

```bash
exit
multipass delete labvm
multipass purge
```

9. Using VirtualBox instead (GUI)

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

## If something goes wrong
- **multipass: command not found**: sudo snap install multipass
- **launch failed / timed out**: Make sure virtualization (VT-x / AMD-V) is enabled in BIOS, then retry.
