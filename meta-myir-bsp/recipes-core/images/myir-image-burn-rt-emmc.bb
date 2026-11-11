SUMMARY = "MYIR YM62x eMMC burn image (RT target, SD boot)"
DESCRIPTION = "Minimal SD-boot image that flashes the MYIR YM62x RT eMMC product image"

require recipes-core/images/tisdk-base-image.bb

LICENSE = "MIT"
COMPATIBLE_MACHINE = "ti-soc"

IMAGE_FSTYPES += "wic"
IMAGE_FSTYPES:remove = "cpio.xz"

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

# The burn environment is transient and does not need extra free space.
IMAGE_OVERHEAD_FACTOR = "1.1"
IMAGE_ROOTFS_EXTRA_SPACE = "0"

export IMAGE_BASENAME = "myir-image-burn-rt-emmc"
