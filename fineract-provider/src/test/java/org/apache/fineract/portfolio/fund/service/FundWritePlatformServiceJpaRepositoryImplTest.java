package org.apache.fineract.portfolio.fund.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FundWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FundWritePlatformServiceJpaRepositoryImpl obj = new FundWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}