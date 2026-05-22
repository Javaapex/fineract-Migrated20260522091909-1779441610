package org.apache.fineract.accounting.financialactivityaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FinancialActivityAccountDataValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FinancialActivityAccountDataValidator obj = new FinancialActivityAccountDataValidator();
        assertNotNull(obj);
    }
}