package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositApplicationProcessWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DepositApplicationProcessWritePlatformServiceJpaRepositoryImpl obj = new DepositApplicationProcessWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}