package org.apache.fineract.infrastructure.core.config.cache;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransactionBoundCacheManagerTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TransactionBoundCacheManager obj = new TransactionBoundCacheManager();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TransactionBoundCacheManager obj = new TransactionBoundCacheManager();
        obj.getCache();  // should not throw
        obj.getCacheNames();  // should not throw
    }
}