KERNEL_GIT_URI = "git://github.com/MYIR-TI/myir-ti-linux.git"
KERNEL_GIT_PROTOCOL = "https"

BRANCH = "develop-ym62x-linux-6.18.y_12.01.00.05.03"

SRCREV = "533589cf904f14563804fd6c3977f078f9ad1b3c"

# Blacklist the in-tree powervr DRM driver: the rootfs only ships TI's
# rgx.fw.33.15.11.3 firmware, not powervr/rogue_33.15.11.3_v1.fw, so its
# probe always fails with -2. The functional GPU driver is TI's
# out-of-tree pvrsrvkm (ti-img-rogue-driver), which is not affected.
KERNEL_MODULE_PROBECONF += "powervr"
module_conf_powervr = "blacklist powervr"
