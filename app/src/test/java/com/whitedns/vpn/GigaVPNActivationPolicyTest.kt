package com.whitedns.vpn

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GigaVPNActivationPolicyTest {
    @Test
    fun connectRequiresBothTokenAndProfilesOnEveryAttempt() {
        assertTrue(GigaVPNActivationPolicy.canConnect(hasToken = true, hasProfiles = true))
        assertFalse(GigaVPNActivationPolicy.canConnect(hasToken = false, hasProfiles = true))
        assertFalse(GigaVPNActivationPolicy.canConnect(hasToken = true, hasProfiles = false))
        assertFalse(GigaVPNActivationPolicy.canConnect(hasToken = false, hasProfiles = false))
    }
}
