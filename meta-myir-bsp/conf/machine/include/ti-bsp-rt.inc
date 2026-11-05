# Select the PREEMPT_RT kernel variant for MYIR RT machines.
require conf/machine/include/ti-bsp.inc

PREFERRED_PROVIDER_virtual/kernel = "linux-ti-staging-rt"
