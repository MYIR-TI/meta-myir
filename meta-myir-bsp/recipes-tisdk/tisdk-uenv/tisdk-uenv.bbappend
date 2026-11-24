# Ship a uEnv.txt that adds vt.global_cursor_default=0 and fbcon=map:1 to
# the kernel command line (see uEnv.txt).  The file replaces meta-arago's
# copy through FILESEXTRAPATHS.
FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"
