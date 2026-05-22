package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsProductWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsProductWritePlatformServiceJpaRepositoryImpl obj = new SavingsProductWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}