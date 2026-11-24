# Restore the ifconfig/netstat/route applets that upstream oe-core disabled
# in the Wrynose busybox defconfig (they were enabled in SDK 2.0.0).
FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"
SRC_URI += "file://busybox-restore-net-tools.cfg"
