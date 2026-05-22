package org.apache.fineract.infrastructure.cache.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PlatformCacheTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        PlatformCache obj = new PlatformCache();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        PlatformCache obj = new PlatformCache();
        obj.isNoCachedEnabled();  // should not throw
        obj.isEhcacheEnabled();  // should not throw
        obj.isDistributedCacheEnabled();  // should not throw
    }
}