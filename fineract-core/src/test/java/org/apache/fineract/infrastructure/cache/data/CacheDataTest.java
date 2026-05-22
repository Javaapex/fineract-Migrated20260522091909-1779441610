package org.apache.fineract.infrastructure.cache.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CacheDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CacheData obj = new CacheData();
        assertNotNull(obj);
    }
}