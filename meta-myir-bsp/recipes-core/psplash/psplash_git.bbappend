# Replace the TI (txn-logo.png) psplash logo with the MYIR logo.
#
# meta-arago-distro (BBFILE_PRIORITY 10) sets SPLASH_IMAGES to txn-logo.png in
# psplash-arago.inc; meta-myir-bsp has priority 7, so a plain assignment here
# would be overridden.  forcevariable is applied last regardless of layer
# order.
FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"
SPLASH_IMAGES:forcevariable = "file://myir-logo.png;outsuffix=default"

# Replace the upstream gray progress-bar frame with a white one that
# matches the black splash background.
SRC_URI += "file://psplash-bar.png"

# psplash's do_compile is a Python function, so the bar image must be put
# in place from a shell task instead.
do_configure:append() {
    install -m 0644 ${UNPACKDIR}/psplash-bar.png ${S}/base-images/psplash-bar.png
    rm -f ${S}/psplash-bar-img.h ${B}/psplash-bar-img.h
}

# Start psplash as soon as /dev/fb0 exists instead of waiting for udev to
# mark dev-fb0.device ready (that took ~8s on this board).  The unit is
# pulled in by sysinit.target; the udev fb.rules trigger stays harmless.
# psplash-start@.service replaces the oe-core copy through FILESEXTRAPATHS.
# The template itself must not be enabled (systemd refuses to enable
# psplash-start@.service directly); only the fb0 instance is wanted.
SYSTEMD_SERVICE:${PN}:remove = "psplash-start@.service"
SYSTEMD_SERVICE:${PN}:append = " psplash-start@fb0.service"

# The template is still installed and used as the source for the fb0
# instance, but systemd.bbclass no longer adds it to FILES once it is
# removed from SYSTEMD_SERVICE.
FILES:${PN} += "${systemd_system_unitdir}/psplash-start@.service"

# The MYIR logo is transparent; psplash must fill the screen with a solid
# background instead of the color chosen by meta-arago/upstream.  Do this
# after all patches are applied so it does not depend on patch order.
# (Temporarily black to evaluate a dark splash background.)
do_configure:prepend() {
    sed -i 's/^#define PSPLASH_BACKGROUND_COLOR .*/#define PSPLASH_BACKGROUND_COLOR 0x00,0x00,0x00/' ${S}/psplash-colors.h
    sed -i 's/^#define PSPLASH_BAR_BACKGROUND_COLOR .*/#define PSPLASH_BAR_BACKGROUND_COLOR 0x00,0x00,0x00/' ${S}/psplash-colors.h
    sed -i 's/^#define PSPLASH_BAR_COLOR .*/#define PSPLASH_BAR_COLOR 0xff,0xff,0xff/' ${S}/psplash-colors.h
}

# The boot progress bar is disabled by default.  To enable it, comment out
# the PACKAGECONFIG:remove line below.
PACKAGECONFIG:remove = "progress-bar"

# Alternatively, uncomment the following line to make the intent explicit,
# and also comment out the PACKAGECONFIG:remove line above.
# PACKAGECONFIG:append = " progress-bar"
