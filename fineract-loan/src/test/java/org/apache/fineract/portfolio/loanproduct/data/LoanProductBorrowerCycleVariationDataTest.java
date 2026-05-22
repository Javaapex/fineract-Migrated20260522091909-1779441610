package org.apache.fineract.portfolio.loanproduct.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductBorrowerCycleVariationDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanProductBorrowerCycleVariationData obj = new LoanProductBorrowerCycleVariationData(null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getLoanProductParamType();
        obj.getLoanProductValueConditionType();
    }
}