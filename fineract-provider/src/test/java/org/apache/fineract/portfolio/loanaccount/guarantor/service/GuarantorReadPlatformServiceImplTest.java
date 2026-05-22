package org.apache.fineract.portfolio.loanaccount.guarantor.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GuarantorReadPlatformServiceImpl obj = new GuarantorReadPlatformServiceImpl(null, null, null, null);
        assertNotNull(obj);
    }
}