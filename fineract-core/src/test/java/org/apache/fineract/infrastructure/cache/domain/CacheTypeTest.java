package org.apache.fineract.infrastructure.cache.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CacheTypeTest {

    @Test
    @DisplayName("Test CacheType enum values")
    void testValues() throws Exception {
        CacheType[] vals = CacheType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (CacheType v : vals) {
            assertEquals(v, CacheType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (CacheType v : CacheType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (CacheType v : CacheType.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test isNoCache")
    void test_isNoCache() throws Exception {
        for (CacheType v : CacheType.values()) {
            assertNotNull(v.isNoCache());
        }
    }

    @Test
    @DisplayName("Test isEhcache")
    void test_isEhcache() throws Exception {
        for (CacheType v : CacheType.values()) {
            assertNotNull(v.isEhcache());
        }
    }

    @Test
    @DisplayName("Test isDistributedCache")
    void test_isDistributedCache() throws Exception {
        for (CacheType v : CacheType.values()) {
            assertNotNull(v.isDistributedCache());
        }
    }
}