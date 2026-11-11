SUMMARY = "MYIR YM62x RT eMMC product image"
DESCRIPTION = "MYIR YM62x 3.0.0 eMMC product image for the PREEMPT_RT machine"

require recipes-core/images/tisdk-base-image.bb

LICENSE = "MIT"
COMPATIBLE_MACHINE = "ti-soc"

IMAGE_FSTYPES += "wic"
IMAGE_FSTYPES:remove = "cpio.xz"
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

# The TI full image pulls docker; the MYIR product image does not need it.
IMAGE_INSTALL:remove = "docker"

export IMAGE_BASENAME = "myir-image-rt-emmc"
