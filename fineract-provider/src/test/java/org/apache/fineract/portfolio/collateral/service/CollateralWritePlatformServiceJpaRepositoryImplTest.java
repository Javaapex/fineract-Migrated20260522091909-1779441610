package org.apache.fineract.portfolio.collateral.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralWritePlatformServiceJpaRepositoryImpl obj = new CollateralWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}