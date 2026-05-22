package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositProductWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RecurringDepositProductWritePlatformServiceJpaRepositoryImpl obj = new RecurringDepositProductWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}