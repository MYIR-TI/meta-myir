SUMMARY = "Unload btnxpuart before reboot/shutdown"
DESCRIPTION = "Unload btnxpuart before bluetooth.service stops to avoid the \
btnxpuart_close scheduling-while-atomic reboot panic on AM62x."

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

# Workaround for a probabilistic reboot panic: with Bluetooth up, the
# btnxpuart close path runs the serdev/tty close in atomic context and
# omap8250 runtime PM may sleep, causing "scheduling while atomic" and
# a kernel panic on reboot/shutdown.
SRC_URI = " \
    file://bt-stop.sh \
    file://bt-stop.service \
"

S = "${UNPACKDIR}"

inherit systemd

do_install() {
    install -d ${D}${sbindir}
    install -m 0755 ${UNPACKDIR}/bt-stop.sh ${D}${sbindir}/bt-stop.sh

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/bt-stop.service \
        ${D}${systemd_system_unitdir}/bt-stop.service
}

SYSTEMD_SERVICE:${PN} = "bt-stop.service"
SYSTEMD_AUTO_ENABLE = "enable"

FILES:${PN} = " \
    ${sbindir}/bt-stop.sh \
    ${systemd_system_unitdir}/bt-stop.service \
"
