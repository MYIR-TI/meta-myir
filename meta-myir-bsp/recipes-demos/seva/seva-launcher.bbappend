# Keep the SEVA launcher installed but do not start it at boot.
# Start it manually with: systemctl start seva-launcher
SYSTEMD_AUTO_ENABLE:${PN} = "disable"

# seva-launcher RDEPENDS on docker-compose, which pulls docker-moby,
# containerd and runc into the image.  The MYIR product image does not ship
# docker (SDK 2.0.0 did not either), so drop that runtime dependency.
# Features in the launcher that need docker will not be available.
RDEPENDS:${PN}:remove = "docker-compose"
