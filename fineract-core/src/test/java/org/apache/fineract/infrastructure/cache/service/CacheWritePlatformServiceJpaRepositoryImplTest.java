package org.apache.fineract.infrastructure.cache.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CacheWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CacheWritePlatformServiceJpaRepositoryImpl obj = new CacheWritePlatformServiceJpaRepositoryImpl(null, null);
        assertNotNull(obj);
    }
}