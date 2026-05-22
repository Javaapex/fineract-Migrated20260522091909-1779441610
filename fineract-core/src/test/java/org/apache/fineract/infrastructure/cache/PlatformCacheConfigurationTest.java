package org.apache.fineract.infrastructure.cache;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PlatformCacheConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PlatformCacheConfiguration obj = new PlatformCacheConfiguration();
        assertNotNull(obj);
    }
}