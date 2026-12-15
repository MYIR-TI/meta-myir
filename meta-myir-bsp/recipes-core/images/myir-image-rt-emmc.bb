SUMMARY = "MYIR YM62x RT eMMC product image"
DESCRIPTION = "MYIR YM62x 3.0.0 eMMC product image for the PREEMPT_RT machine"

require recipes-core/images/tisdk-base-image.bb

# Generate the Qt6 SDK integration files (qt.conf, environment-setup.d/qt6.sh,
# Qt6Toolchain.cmake).  Without this the image SDK only has the Qt host tools
# and Qt Creator cannot recognise the target Qt (qmake -query QT_ARCH is
# Unknown, OE_QMAKE_* variables are missing).
inherit populate_sdk_qt6_base

LICENSE = "MIT"
COMPATIBLE_MACHINE = "ti-soc"

IMAGE_FSTYPES += "wic"
IMAGE_FSTYPES:remove = "cpio.xz"

# Kernel Image/DTB/FIT are copied into the bootfs FAT partition by WIC.
# Keep them out of the rootfs /boot directory and make sure the deploy
# artifacts exist before the WIC image is assembled.
do_image_wic[depends] += "virtual/kernel:do_deploy ti-kernel-fitimage:do_deploy"

myir_bootfs_cleanup() {
    rm -rf ${IMAGE_ROOTFS}/boot/Image* ${IMAGE_ROOTFS}/boot/dtb ${IMAGE_ROOTFS}/boot/fitImage* ${IMAGE_ROOTFS}/boot/EFI
}
ROOTFS_POSTPROCESS_COMMAND:append = " myir_bootfs_cleanup;"
IMAGE_FEATURES += "package-management splash"

DEFAULT_TIMEZONE = "Asia/Shanghai"

MYIR_DEFAULT_IMAGE_EXTRA_INSTALL ?= ""

IMAGE_INSTALL += " \
    ti-test \
    packagegroup-arago-multimedia \
    packagegroup-arago-graphics \
    packagegroup-arago-connectivity \
    packagegroup-arago-crypto \
    ti-gst-plugins \
    ti-gst-utils \
    v4l-utils \
    hmi \
    lvgl-demo \
    myir-tool \
    timezone-setup \
    psplash \
    measy-listen-dev \
    auto-run \
    ppp-quectel \
    quectel-cm \
    fw-env-emmc \
    fgl297-fw \
    ${MYIR_DEFAULT_IMAGE_EXTRA_INSTALL} \
"

# System tools not covered by ti-test.
IMAGE_INSTALL += " \
    sudo \
    watchdog \
    mmc-utils \
    iproute2-ss \
    irqbalance \
    libubootenv-bin \
    kexec-tools \
    kdump \
    ptpd \
    sysrepo \
    open62541 \
    protobuf \
    ccief-basic \
    python3-pip \
    oprofile \
    git \
"

# PRU/rpmsg helpers not covered by the ti-test packagegroup.
IMAGE_INSTALL += " \
    pru-icss-rpmsg-echo \
    pru-icss-halt \
    statcol \
    ti-librpmsg-dma \
"

# Hardware/media test helpers not included in ti-test base.
IMAGE_INSTALL += " \
    yavta \
    gst-devtools \
"

# GPU compute/display runtime.
IMAGE_INSTALL += " \
    libopencl-rogue \
    opencl-icd-loader \
    mesa-vulkan-drivers \
    vulkan-loader \
    vulkan-tools \
    gtk+3 \
"

# TI demo launcher for functional testing; it pulls the ML runtime and
# analytics-demo-data (~306M).
IMAGE_INSTALL += " \
    ti-apps-launcher \
"

# NXP 88W8997 Bluetooth firmware for btnxpuart.  linux-firmware ships the
# driver's legacy fallback names (uartuart8997_bt_v4.bin / uartuart8987_bt.bin);
# btnxpuart requests the new names first and falls back to these when absent.
# helper_uart_3000000.bin is needed for the initial firmware download.
IMAGE_INSTALL += " \
    linux-firmware-nxp8997-common \
    linux-firmware-nxp8987-sdio \
    myir-wifi-modules \
"

# OpenSSH client + sshd replaces dropbear (removed in packagegroup-arago-base).
IMAGE_INSTALL += " \
    openssh \
    openssh-ssh \
    openssh-scp \
    openssh-sftp \
    openssh-sftp-server \
    openssh-keygen \
    openssh-sshd \
"

# RT BT startup: keep btnxpuart out of the early boot and let bt-init.service
# load it after the combo WiFi firmware is active.  BlueZ must not auto-enable
# hci0 before that service has brought the controller up.
IMAGE_INSTALL += " \
    bt-init \
"

# Workaround for probabilistic reboot panic in btnxpuart_close():
# unload btnxpuart before bluetooth.service stops.
IMAGE_INSTALL += " \
    bt-stop \
"

myir_bt_policy() {
    if [ -f ${IMAGE_ROOTFS}${sysconfdir}/bluetooth/main.conf ]; then
        sed -i 's/^[# ]*AutoEnable=.*/AutoEnable=false/' \
            ${IMAGE_ROOTFS}${sysconfdir}/bluetooth/main.conf
        grep -q '^AutoEnable=false' ${IMAGE_ROOTFS}${sysconfdir}/bluetooth/main.conf || \
            sed -i '/^\[Policy\]/a AutoEnable=false' \
                ${IMAGE_ROOTFS}${sysconfdir}/bluetooth/main.conf
    fi
}
ROOTFS_POSTPROCESS_COMMAND:append = " myir_bt_policy;"

# Docker is intentionally not installed in RT images: ti_rt.config disables
# the cgroup/netfilter features docker needs, so dockerd cannot initialize.

# Qt6 host tools for the image SDK: qmake6, moc, rcc, uic, qmlcachegen.
# meta-qt6 only adds these through populate_sdk_qt6, which is used by
# meta-toolchain-qt6 but not by image SDKs.
TOOLCHAIN_HOST_TASK:append = " nativesdk-packagegroup-qt6-toolchain-host-essentials"

# Boot-time analysis helper (systemd-analyze blame / critical-chain) and
# the service that unbinds fbcon from the LCD after psplash has started.
IMAGE_INSTALL += " \
    systemd-analyze \
    fbcon-off \
"

# systemd-networkd-wait-online can block network-online.target for minutes
# while DHCP comes up; docker/strongswan pull network-online and then delay
# multi-user.target (and everything ordered after it).  networkd brings the
# interface up on its own, so mask the wait-online helper.
myir_mask_wait_online() {
    ln -sf /dev/null ${IMAGE_ROOTFS}${sysconfdir}/systemd/system/systemd-networkd-wait-online.service
}
ROOTFS_POSTPROCESS_COMMAND:append = " myir_mask_wait_online;"

# Do not run a getty on tty1: its login prompt is drawn on the LCD through
# fbcon and covers the boot splash.  Serial gettys stay available.
myir_disable_tty1_getty() {
    ln -sf /dev/null ${IMAGE_ROOTFS}${sysconfdir}/systemd/system/getty@tty1.service
}
ROOTFS_POSTPROCESS_COMMAND:append = " myir_disable_tty1_getty;"

# Use GNU coreutils (dd, ls, cp, ...) instead of BusyBox applets.
IMAGE_INSTALL:append = " coreutils"

export IMAGE_BASENAME = "myir-image-rt-emmc"
