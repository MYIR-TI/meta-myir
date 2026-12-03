SUMMARY = "Load mwifiex_sdio early for 88W8997 WiFi/BT coexistence"
DESCRIPTION = "systemd-modules-load loads mwifiex_sdio before btnxpuart probes \
the Bluetooth UART, so the combo WiFi firmware becomes active first and the \
bootloader-triggered BT firmware download does not disturb WiFi."

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://wifi.conf"

S = "${UNPACKDIR}"

do_install() {
    install -d ${D}${sysconfdir}/modules-load.d
    install -m 0644 ${UNPACKDIR}/wifi.conf ${D}${sysconfdir}/modules-load.d/
}

FILES:${PN} = "${sysconfdir}/modules-load.d/wifi.conf"
