# Local development: the buildhistory entry records a higher package
# revision (r0.5) than the current recipe (r0.3), so the packagedata
# check reports version-going-backwards.  No package feeds are published
# from these builds, so downgrade the check for this recipe only.
ERROR_QA:remove = "version-going-backwards"
