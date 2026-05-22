package org.apache.fineract.accounting.financialactivityaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FinancialActivityAccountRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FinancialActivityAccountRepositoryWrapper obj = new FinancialActivityAccountRepositoryWrapper(null);
        assertNotNull(obj);
    }
}