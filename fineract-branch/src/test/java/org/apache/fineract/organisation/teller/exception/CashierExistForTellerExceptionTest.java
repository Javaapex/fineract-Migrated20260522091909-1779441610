package org.apache.fineract.organisation.teller.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CashierExistForTellerExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CashierExistForTellerException obj = new CashierExistForTellerException(1L);
        assertNotNull(obj);
    }
}