package org.apache.fineract.portfolio.loanproduct.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductsDetailsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanProductsDetailsApiResource obj = new LoanProductsDetailsApiResource();
        assertNotNull(obj);
    }
}