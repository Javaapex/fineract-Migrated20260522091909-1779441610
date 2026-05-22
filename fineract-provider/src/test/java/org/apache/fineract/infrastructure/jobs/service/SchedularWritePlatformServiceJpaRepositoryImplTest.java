package org.apache.fineract.infrastructure.jobs.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SchedularWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SchedularWritePlatformServiceJpaRepositoryImpl obj = new SchedularWritePlatformServiceJpaRepositoryImpl(null, null, null, null);
        assertNotNull(obj);
    }
}