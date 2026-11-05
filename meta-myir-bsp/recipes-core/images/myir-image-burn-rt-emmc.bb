SUMMARY = "MYIR YM62x eMMC burn image (RT target, SD boot)"
DESCRIPTION = "SD-boot image that flashes the MYIR YM62x RT eMMC product image"

require ${THISDIR}/myir-image-rt-emmc.bb

LICENSE = "MIT"
COMPATIBLE_MACHINE = "ti-soc"

IMAGE_INSTALL += "fac-burn-emmc-rt"

export IMAGE_BASENAME = "myir-image-burn-rt-emmc"
