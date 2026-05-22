package org.apache.fineract.infrastructure.core.config.cache;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SpecifiedCacheSupportingCacheManagerTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SpecifiedCacheSupportingCacheManager obj = new SpecifiedCacheSupportingCacheManager();
        assertNotNull(obj);
        obj.setDelegateCacheManager(null);
        obj.setNoOpCacheManager(null);
        obj.setSupportedCaches(null);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SpecifiedCacheSupportingCacheManager obj = new SpecifiedCacheSupportingCacheManager();
        obj.getCache();  // should not throw
        obj.getCacheNames();  // should not throw
    }
}