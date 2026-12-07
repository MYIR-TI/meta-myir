SUMMARY = "Bring up the 88W8997 Bluetooth after the combo WiFi firmware is ready"
DESCRIPTION = "Blacklist btnxpuart at boot and load it from a oneshot service once \
the NXP combo WiFi firmware is active, then bring hci0 up."

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = " \
    file://bt-init.sh \
    file://bt-init.service \
    file://blacklist-btnxpuart.conf \
"

S = "${UNPACKDIR}"

inherit systemd

RDEPENDS:${PN} += "bluez5"

do_install() {
    install -d ${D}${sbindir}
    install -m 0755 ${UNPACKDIR}/bt-init.sh ${D}${sbindir}/bt-init.sh

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/bt-init.service ${D}${systemd_system_unitdir}/bt-init.service

    install -d ${D}${sysconfdir}/modprobe.d
    install -m 0644 ${UNPACKDIR}/blacklist-btnxpuart.conf \
        ${D}${sysconfdir}/modprobe.d/blacklist-btnxpuart.conf
}

SYSTEMD_SERVICE:${PN} = "bt-init.service"
SYSTEMD_AUTO_ENABLE = "enable"

FILES:${PN} = " \
    ${sbindir}/bt-init.sh \
    ${systemd_system_unitdir}/bt-init.service \
    ${sysconfdir}/modprobe.d/blacklist-btnxpuart.conf \
"
