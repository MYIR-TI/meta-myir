# Keep the kernel, DTBs/overlays and FIT image in the bootfs FAT partition.
# U-Boot's legacy boot path loads these from the bootfs partition instead of
# the rootfs /boot directory.  This also prepares the layout for a future
# A/B bootfs OTA scheme.
IMAGE_BOOT_FILES += " Image fitImage *.dtb;dtb/myir/ *.dtbo;dtb/myir/ "
IMAGE_EFI_BOOT_FILES += " Image fitImage *.dtb;dtb/myir/ *.dtbo;dtb/myir/ "

# The files above come from the deploy directory; they must not also be
# installed into the rootfs by the kernel packages.
MACHINE_ESSENTIAL_EXTRA_RDEPENDS:remove = "kernel-image-image ti-kernel-fitimage"

# Drop the TI eth0 config at rootfs time.  The systemd bbappend installs
# 05-eth0/05-eth1, but meta-arago's do_install:append runs after ours and
# would otherwise re-add 10-eth.network.  Keep 15-eth.network as fallback.
myir_network_cleanup() {
    rm -f ${IMAGE_ROOTFS}${sysconfdir}/systemd/network/10-eth.network
}
ROOTFS_POSTPROCESS_COMMAND:append = " myir_network_cleanup;"
