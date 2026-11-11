# git and ltp-ddt are development/test-host tools, not needed on the target.
RDEPENDS:${PN}:remove = "git"
RDEPENDS:${PN}-ti-tools:remove = "ltp-ddt"
