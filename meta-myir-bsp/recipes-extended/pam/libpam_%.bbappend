# Prefer the TI PowerVR Gallium driver for Mesa EGL/GLES.  Without this Mesa
# may fall back to llvmpipe (software rendering), which makes Qt applications
# very slow.  pam_env reads this for login/sshd sessions; emptty does not use
# pam_env, so its weston session gets the GPU through the early pvrsrvkm load.
do_install:append:class-target() {
    if ! grep -q '^GALLIUM_DRIVER=' ${D}${sysconfdir}/environment; then
        echo "GALLIUM_DRIVER=pvr" >> ${D}${sysconfdir}/environment
    fi
}
