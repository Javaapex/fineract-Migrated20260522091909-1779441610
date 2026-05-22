package org.apache.fineract.portfolio.loanproduct.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductInterestRecalculationDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanProductInterestRecalculationData obj = new LoanProductInterestRecalculationData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, null, null, null);
        assertNotNull(obj);
        obj.isArrearsBasedOnOriginalSchedule();
        obj.isCompoundingToBePostedAsTransaction();
        obj.isIsArrearsBasedOnOriginalSchedule();
        obj.isIsCompoundingToBePostedAsTransaction();
    }
}