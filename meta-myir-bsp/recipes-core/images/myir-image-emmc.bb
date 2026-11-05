SUMMARY = "MYIR YM62x eMMC product image"
DESCRIPTION = "MYIR YM62x 3.0.0 eMMC product image based on TI SDK 12.01"

require recipes-core/images/tisdk-default-image.bb

LICENSE = "MIT"
COMPATIBLE_MACHINE = "ti-soc"

IMAGE_FSTYPES += "wic cpio.xz"
IMAGE_FEATURES += "package-management splash"

DEFAULT_TIMEZONE = "Asia/Shanghai"

MYIR_DEFAULT_IMAGE_EXTRA_INSTALL ?= ""

IMAGE_INSTALL += " \
    hmi \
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

# The TI full image pulls docker; the MYIR product image does not need it.
IMAGE_INSTALL:remove = "docker"

export IMAGE_BASENAME = "myir-image-emmc"
