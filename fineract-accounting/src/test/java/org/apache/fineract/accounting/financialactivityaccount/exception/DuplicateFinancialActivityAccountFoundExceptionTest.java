package org.apache.fineract.accounting.financialactivityaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DuplicateFinancialActivityAccountFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DuplicateFinancialActivityAccountFoundException obj = new DuplicateFinancialActivityAccountFoundException(null);
        assertNotNull(obj);
        obj.getErrorcode();
    }
}