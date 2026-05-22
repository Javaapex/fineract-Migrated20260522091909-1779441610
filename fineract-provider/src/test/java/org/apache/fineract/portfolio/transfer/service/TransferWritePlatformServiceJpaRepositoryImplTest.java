package org.apache.fineract.portfolio.transfer.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransferWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TransferWritePlatformServiceJpaRepositoryImpl obj = new TransferWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}