package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTermVariationsDataWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanTermVariationsDataWrapper obj = new LoanTermVariationsDataWrapper(null);
        assertNotNull(obj);
        obj.hasVariation();
        obj.hasDueDateVariation();
        obj.hasExceptionVariation();
    }
}