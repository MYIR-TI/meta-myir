SUMMARY = "fac-burn-emmc configure files"
DESCRIPTION = "fac-burn-emmc files"

LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://licenses/GPL-2;md5=94d55d512a9ba36caa9b7df079bae19f"
PV = "0.1"
PR = "v2"

DEPENDS += "systemd"
inherit systemd

# The eMMC target image is built separately with MACHINE=myd-ym62x-emmc;
# this recipe reads its files from ${DEPLOY_DIR_IMAGE}/../myd-ym62x-emmc/.
# Always run do_install to pick up updated image files
do_install[nostamp] = "1"

SRC_URI = " \
		file://usr/lib/systemd/system/fac-burn-emmc.service \
		file://root/mfgimage/burn_emmc.sh \
		file://licenses/GPL-2 \
"

S = "${UNPACKDIR}"

dirs755 = "/usr \
		  /usr/lib \
		  /usr/lib/systemd \
		  /usr/lib/systemd/system \
		  /root \
		  /root/mfgimage \
"

do_install (){
	for d in ${dirs755}; do
		install -m 0755 -d ${D}$d
	done

	install -m 0644 ${UNPACKDIR}/usr/lib/systemd/system/fac-burn-emmc.service ${D}/usr/lib/systemd/system 

	install -m 0755 ${UNPACKDIR}/root/mfgimage/burn_emmc.sh ${D}/root/mfgimage
	
	# Prefer the canonical myd-ym62x-emmc deploy directory, fall back to
	# the myd-ym62x alias for existing local builds.
	emmc_deploy="${DEPLOY_DIR_IMAGE}/../myd-ym62x-emmc"
	[ -d "$emmc_deploy" ] || emmc_deploy="${DEPLOY_DIR_IMAGE}/../myd-ym62x"
	emmc_wic="$emmc_deploy/myir-image-emmc-myd-ym62x-emmc.rootfs.wic"
	[ -f "$emmc_wic" ] || emmc_wic="$emmc_deploy/myir-image-emmc-myd-ym62x.rootfs.wic"

	# Install boot files from the eMMC deploy directory if they exist
	if [ -f "$emmc_deploy/tiboot3-am62x-gp-evm.bin" ]; then
		install -m 0755 "$emmc_deploy/tiboot3-am62x-gp-evm.bin" ${D}/root/mfgimage/tiboot3.bin
	else
		bbwarn "Boot file not found: $emmc_deploy/tiboot3-am62x-gp-evm.bin"
	fi
	if [ -f "$emmc_deploy/tispl.bin" ]; then
		install -m 0755 "$emmc_deploy/tispl.bin" ${D}/root/mfgimage
	else
		bbwarn "Boot file not found: $emmc_deploy/tispl.bin"
	fi
	if [ -f "$emmc_deploy/u-boot.img" ]; then
		install -m 0755 "$emmc_deploy/u-boot.img" ${D}/root/mfgimage
	else
		bbwarn "Boot file not found: $emmc_deploy/u-boot.img"
	fi

	# Install rootfs wic image from the eMMC deploy directory
	# Remove old file first to ensure it's updated
	if [ -f "$emmc_wic" ]; then
		rm -f ${D}/root/mfgimage/rootfs.wic
		install -m 0755 "$emmc_wic" ${D}/root/mfgimage/rootfs.wic
	else
		bbwarn "WIC image not found: $emmc_wic"
	fi
}

FILES:${PN} = "\
		/root \
		/root/mfgimage \
		/root/mfgimage/* \
		/usr \
		/usr/lib \
		/usr/lib/systemd \
		/usr/lib/systemd/system \
		/usr/lib/systemd/system/fac-burn-emmc.service \
"
SYSTEMD_PACKAGES = "${PN}"
SYSTEMD_SERVICE:${PN} = "fac-burn-emmc.service"
SYSTEMD_AUTO_ENABLE = "enable"

# Skip QA check for buildpaths in WIC image file
# The WIC image is a binary file that may contain build path references,
# but this doesn't affect functionality as it's used for flashing EMMC
INSANE_SKIP:${PN} += "buildpaths"

