package org.apache.fineract.adhocquery.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdHocWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AdHocWritePlatformServiceJpaRepositoryImpl obj = new AdHocWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}