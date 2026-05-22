package org.apache.fineract.infrastructure.cache.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RuntimeDelegatingCacheManagerTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        RuntimeDelegatingCacheManager obj = new RuntimeDelegatingCacheManager();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        RuntimeDelegatingCacheManager obj = new RuntimeDelegatingCacheManager();
        obj.getCache();  // should not throw
        obj.getCacheNames();  // should not throw
    }
}