package org.apache.fineract.accounting.financialactivityaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FinancialActivityAccountNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FinancialActivityAccountNotFoundException obj = new FinancialActivityAccountNotFoundException(null);
        assertNotNull(obj);
    }
}