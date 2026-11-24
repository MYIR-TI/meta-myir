SUMMARY = "Unbind fbcon from the LCD framebuffer"
DESCRIPTION = "Keep VT/getty/emptty text and the cursor off the LCD; psplash \
and weston keep using fb0/DRM directly.  Runs after psplash starts, so the \
kernel logo is still shown."

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://disable-fbcon.service"

S = "${UNPACKDIR}"

inherit systemd

do_install() {
    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/disable-fbcon.service ${D}${systemd_system_unitdir}/
}

SYSTEMD_SERVICE:${PN} = "disable-fbcon.service"
SYSTEMD_AUTO_ENABLE = "enable"

FILES:${PN} = "${systemd_system_unitdir}/disable-fbcon.service"
