SUMMARY = "MYIR YM62x eMMC burn image (RT target, SD boot)"
DESCRIPTION = "Minimal SD-boot image that flashes the MYIR YM62x RT eMMC product image"

require recipes-core/images/tisdk-base-image.bb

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

IMAGE_INSTALL += " \
    fac-burn-emmc-rt \
    ti-test \
    packagegroup-arago-multimedia \
    ti-gst-plugins \
    ti-gst-utils \
    v4l-utils \
    gst-devtools \
    yavta \
    mmc-utils \
    e2fsprogs-resize2fs \
    xz \
"

# Firmware parity with the product images, so the SD boot/burn environment
# does not look like a broken BSP when the WiFi/BT/connectivity stack probes.
IMAGE_INSTALL += " \
    fgl297-fw \
    linux-firmware-nxp8997-common \
    linux-firmware-nxp8987-sdio \
    linux-firmware-ibt-18 \
    linux-firmware-iwlwifi-3160-17 \
    linux-firmware-iwlwifi-8000c \
    linux-firmware-iwlwifi-8265 \
    linux-firmware-iwlwifi-9260 \
    myir-wifi-modules \
    wireless-regdb-static \
    wl18xx-fw \
    wl18xx-target-scripts \
    wlconf \
    cc33xx-fw \
"

# Basic remote-access and debug tools only.  No product UI: hmi (mxapp2),
# lvgl-demo, ti-apps-launcher and docker are intentionally absent;
# psplash is kept for a sane boot screen.
IMAGE_INSTALL += " \
    openssh \
    openssh-ssh \
    openssh-scp \
    openssh-sftp \
    openssh-sftp-server \
    openssh-keygen \
    openssh-sshd \
    systemd-analyze \
    iproute2-ss \
    strace \
    gdb \
    gdbserver \
    ltrace \
    perf \
    myir-tool \
    libubootenv-bin \
    fw-env-emmc \
    psplash \
"

# The burn environment is transient and does not need extra free space.
IMAGE_OVERHEAD_FACTOR = "1.1"
IMAGE_ROOTFS_EXTRA_SPACE = "0"

# Use GNU coreutils (dd, ls, cp, ...) instead of BusyBox applets.
IMAGE_INSTALL:append = " coreutils"

export IMAGE_BASENAME = "myir-image-burn-rt-emmc"
