package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTermVariationsDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanTermVariationsData obj = new LoanTermVariationsData(null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getTermVariationType();
        obj.isApplicable();
        obj.isApplicable();
        obj.isSpecificToInstallment();
        obj.isIsSpecificToInstallment();
        obj.isProcessed();
    }
}