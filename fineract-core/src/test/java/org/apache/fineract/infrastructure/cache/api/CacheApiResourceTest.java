package org.apache.fineract.infrastructure.cache.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CacheApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CacheApiResource obj = new CacheApiResource();
        assertNotNull(obj);
    }
}