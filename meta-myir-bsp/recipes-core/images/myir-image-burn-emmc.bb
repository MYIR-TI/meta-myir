SUMMARY = "MYIR YM62x eMMC burn image (SD boot)"
DESCRIPTION = "SD-boot image that flashes the MYIR YM62x eMMC product image"

require ${THISDIR}/myir-image-emmc.bb

LICENSE = "MIT"
COMPATIBLE_MACHINE = "ti-soc"

IMAGE_INSTALL += "fac-burn-emmc"

export IMAGE_BASENAME = "myir-image-burn-emmc"
