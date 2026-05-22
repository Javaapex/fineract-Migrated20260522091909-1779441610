package org.apache.fineract.accounting.financialactivityaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FinancialActivityAccountInvalidExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FinancialActivityAccountInvalidException obj = new FinancialActivityAccountInvalidException(null, null);
        assertNotNull(obj);
        obj.getErrorcode();
    }
}