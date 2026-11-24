# The MYIR product image does not need the Docker runtime.
RDEPENDS:${PN}:remove = "docker"

# Dropbear is replaced by OpenSSH in the MYIR product images.
RDEPENDS:${PN}:remove = "dropbear"
