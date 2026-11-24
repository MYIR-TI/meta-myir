# Load pvrsrvkm from systemd-modules-load at sysinit (~2s) instead of
# waiting for udev coldplug to match the GPU modalias (~11s).  This makes
# /dev/dri/renderD128 available before emptty/weston start, so Mesa picks
# the PowerVR renderer instead of falling back to llvmpipe.
do_install:append() {
    install -d ${D}${sysconfdir}/modules-load.d
    echo "pvrsrvkm" > ${D}${sysconfdir}/modules-load.d/pvrsrvkm.conf
}

FILES:${PN} += "${sysconfdir}/modules-load.d/pvrsrvkm.conf"
