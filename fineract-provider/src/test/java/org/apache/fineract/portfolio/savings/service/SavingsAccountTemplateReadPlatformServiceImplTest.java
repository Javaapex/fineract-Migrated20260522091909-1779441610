package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTemplateReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountTemplateReadPlatformServiceImpl obj = new SavingsAccountTemplateReadPlatformServiceImpl(null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}