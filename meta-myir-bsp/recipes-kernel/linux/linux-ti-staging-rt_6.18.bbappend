require ${THISDIR}/linux-ti-staging-myd.inc

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

# Optional: TI official OLDI clone-mode HACK (two mirrored LVDS panels).
# To enable clone mode, both changes are required and must stay in sync:
#   1) uncomment the SRC_URI line below;
#   2) set name_overlays=myir/myd-am62x-lvds-clone.dtbo in uEnv.txt.
# Default images keep this off and use the single-panel lvds-j6 overlay.
# TI E2E hack, not hardware-validated, not suitable for upstream.
# SRC_URI:append = " file://0001-HACK-Enable-cloned-mode-SL-OLDI.patch"
