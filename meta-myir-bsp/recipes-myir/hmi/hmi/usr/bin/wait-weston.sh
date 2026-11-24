#!/bin/sh
# Wait until weston's logind session is active before starting mxapp2.
#
# The Wayland socket exists before logind finishes activating the session.
# Starting mxapp2 that early lets Qt/EGL open /dev/dri/card1 and take DRM
# master, after which weston's atomic commits fail with EACCES and the HMI
# stays black until emptty is restarted.
i=0
while [ "$i" -lt 100 ]; do
    sid=$(loginctl list-sessions --no-legend 2>/dev/null |
          awk '$3 == "weston" { print $1; exit }')
    if [ -n "$sid" ] &&
       [ "$(loginctl show-session "$sid" -p Active --value 2>/dev/null)" = "yes" ]; then
        exit 0
    fi
    sleep 0.2
    i=$((i + 1))
done
exit 0
