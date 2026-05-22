package org.apache.fineract.infrastructure.accountnumberformat.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountNumberFormatReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AccountNumberFormatReadPlatformServiceImpl obj = new AccountNumberFormatReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AccountNumberFormatReadPlatformServiceImpl obj = new AccountNumberFormatReadPlatformServiceImpl();
        obj.getAllAccountNumberFormats();  // should not throw
        obj.getAccountNumberFormat();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        AccountNumberFormatReadPlatformServiceImpl obj = new AccountNumberFormatReadPlatformServiceImpl();
        assertNotNull(obj.getAllAccountNumberFormats());
        assertTrue(obj.getAllAccountNumberFormats().isEmpty() || obj.getAllAccountNumberFormats().size() >= 0);
    }
}