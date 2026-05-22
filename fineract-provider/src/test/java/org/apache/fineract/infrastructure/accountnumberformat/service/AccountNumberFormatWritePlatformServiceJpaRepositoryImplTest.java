package org.apache.fineract.infrastructure.accountnumberformat.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountNumberFormatWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountNumberFormatWritePlatformServiceJpaRepositoryImpl obj = new AccountNumberFormatWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}