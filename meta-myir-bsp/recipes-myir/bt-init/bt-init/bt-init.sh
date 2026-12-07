#!/bin/sh
# MYIR YM62x RT: wait for the combo WiFi firmware, then bring up Bluetooth.
# The kernel must not auto-probe btnxpuart before the 88W8997 is ready.

START=$(date +%s)

for i in $(seq 1 30); do
    dmesg | grep -q "WLAN FW is active" && break
    sleep 1
done

try=0
while [ $try -lt 24 ]; do
    modprobe -r btnxpuart 2>/dev/null
    modprobe btnxpuart 2>/dev/null
    sleep 2
    hciconfig hci0 up 2>/dev/null
    sleep 1
    if hciconfig hci0 2>/dev/null | grep -q "UP RUNNING"; then
        echo "bt-init: BT UP after $(( $(date +%s) - START ))s (try $try)"
        exit 0
    fi
    try=$((try + 1))
    sleep 3
done

echo "bt-init: failed after $(( $(date +%s) - START ))s"
exit 1
