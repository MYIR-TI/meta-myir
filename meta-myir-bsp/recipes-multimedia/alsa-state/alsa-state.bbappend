# MYIR SGTL5000 mixer defaults, restored by alsa-restore.service.
#
# Do not set CARD_NAME here: meta-tisdk only installs its own asound.state
# when CARD_NAME is non-empty, and would otherwise overwrite this file.
FILESEXTRAPATHS:prepend := "${THISDIR}/alsa-state:"
SRC_URI += "file://myir-asound.state"

do_install:append() {
    install -d ${D}${localstatedir}/lib/alsa
    install -m 0644 ${UNPACKDIR}/myir-asound.state \
        ${D}${localstatedir}/lib/alsa/asound.state
}
