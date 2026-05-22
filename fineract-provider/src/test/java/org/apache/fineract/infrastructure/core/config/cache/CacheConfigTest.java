package org.apache.fineract.infrastructure.core.config.cache;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CacheConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CacheConfig obj = new CacheConfig();
        assertNotNull(obj);
    }
}