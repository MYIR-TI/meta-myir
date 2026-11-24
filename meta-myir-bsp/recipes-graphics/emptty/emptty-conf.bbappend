# Reduce emptty text output (the Arago issue/motd lines).  The remaining
# banner/login prompt is hidden from the LCD by fbcon-off unbinding
# fbcon after psplash starts.
FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRC_URI += "file://wait-drm.conf"

do_install:append() {
    sed -i -e 's/^PRINT_ISSUE=.*/PRINT_ISSUE=false/' \
           -e 's/^PRINT_MOTD=.*/PRINT_MOTD=false/' \
           ${D}${sysconfdir}/emptty/conf

    install -d ${D}${sysconfdir}/systemd/system/emptty.service.d
    install -m 0644 ${UNPACKDIR}/wait-drm.conf \
        ${D}${sysconfdir}/systemd/system/emptty.service.d/wait-drm.conf
}

FILES:${PN} += "${sysconfdir}/systemd/system/emptty.service.d/wait-drm.conf"
