#!/bin/sh
# Unload btnxpuart before reboot/shutdown to avoid the probabilistic reboot
# panic where btnxpuart_close() takes the serdev/tty close path in atomic
# context (scheduling while atomic).  Keep this to module removal only:
# hciconfig hci0 down / bluetoothctl power off take the same failing path.
modprobe -r btnxpuart 2>/dev/null
exit 0
