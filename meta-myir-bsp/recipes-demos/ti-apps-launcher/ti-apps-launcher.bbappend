# Keep the TI demo launcher installed but do not start it at boot.
# Start it manually with: systemctl start ti-apps-launcher
SYSTEMD_AUTO_ENABLE:${PN} = "disable"
