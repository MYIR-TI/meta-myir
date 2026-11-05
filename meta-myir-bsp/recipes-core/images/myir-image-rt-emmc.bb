SUMMARY = "MYIR YM62x RT eMMC product image"
DESCRIPTION = "MYIR YM62x 3.0.0 eMMC product image for the PREEMPT_RT machine"

require ${THISDIR}/myir-image-emmc.bb

LICENSE = "MIT"
COMPATIBLE_MACHINE = "ti-soc"

export IMAGE_BASENAME = "myir-image-rt-emmc"
