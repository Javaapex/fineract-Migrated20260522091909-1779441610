package org.apache.fineract.portfolio.loanproduct.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductBasicDetailsDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanProductBasicDetailsData obj = new LoanProductBasicDetailsData();
        assertNotNull(obj);
    }
}