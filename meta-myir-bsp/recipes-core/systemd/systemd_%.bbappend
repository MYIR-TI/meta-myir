# Give the two MYIR Ethernet ports explicit DHCP configurations.  The
# 05- prefix is earlier than meta-arago's 10-eth.network/15-eth.network,
# so eth0/eth1 match these files first; 15-eth.network remains as the
# fallback for other eth* interfaces (for example a USB Ethernet adapter).
FILESEXTRAPATHS:prepend := "${THISDIR}/systemd:"

SRC_URI += " \
    file://05-eth0.network \
    file://05-eth1.network \
    file://serial-getty-term.conf \
"

do_install:append() {
    install -d ${D}${sysconfdir}/systemd/network
    install -m 0644 ${UNPACKDIR}/05-eth0.network ${D}${sysconfdir}/systemd/network/
    install -m 0644 ${UNPACKDIR}/05-eth1.network ${D}${sysconfdir}/systemd/network/

    # 05-eth0/05-eth1 are the explicit MYIR configs; drop TI's 10-eth.
    # Keep 15-eth.network as the fallback for other eth* interfaces.
    rm -f ${D}${sysconfdir}/systemd/network/10-eth.network

    # Match the xterm-compatible serial terminals used by the team.
    install -d ${D}${sysconfdir}/systemd/system/serial-getty@.service.d
    install -m 0644 ${UNPACKDIR}/serial-getty-term.conf \
        ${D}${sysconfdir}/systemd/system/serial-getty@.service.d/term.conf

    # Only one PulseAudio instance is allowed on the HDMI codec.  Keep the
    # system service and mask the per-user daemon/autospawn path.
    install -d ${D}${sysconfdir}/systemd/user
    ln -sf /dev/null ${D}${sysconfdir}/systemd/user/pulseaudio.service
    ln -sf /dev/null ${D}${sysconfdir}/systemd/user/pulseaudio.socket
}
