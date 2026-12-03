# Use a single system-wide PulseAudio instance for the root-run HMI and
# customer applications.  Starting the weston user daemon as well would make
# two instances open the HDMI codec, which only supports one PCM stream.
#
# The user daemon is masked from systemd_%.bbappend; here we disable client
# autospawn and point clients at the system daemon.
do_install:append() {
    sed -i 's/^; *autospawn.*/autospawn = no/' ${D}${sysconfdir}/pulse/client.conf
    sed -i 's/^; *default-server.*/default-server = unix:\/run\/pulse\/native/' \
        ${D}${sysconfdir}/pulse/client.conf
    grep -q '^default-server' ${D}${sysconfdir}/pulse/client.conf || \
        echo 'default-server = unix:/run/pulse/native' >> ${D}${sysconfdir}/pulse/client.conf

    # Embedded appliance: root and weston clients both connect to the system
    # daemon.  This replaces the default native-protocol line without needing
    # a pulse-access group.
    sed -i 's|^load-module module-native-protocol-unix.*|load-module module-native-protocol-unix auth-anonymous=1|' \
        ${D}${sysconfdir}/pulse/system.pa
    grep -q '^load-module module-native-protocol-unix' ${D}${sysconfdir}/pulse/system.pa || \
        echo 'load-module module-native-protocol-unix auth-anonymous=1' >> ${D}${sysconfdir}/pulse/system.pa
}

SYSTEMD_AUTO_ENABLE:${PN}-server = "enable"
