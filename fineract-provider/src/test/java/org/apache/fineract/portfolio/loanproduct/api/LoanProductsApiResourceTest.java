package org.apache.fineract.portfolio.loanproduct.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanProductsApiResource obj = new LoanProductsApiResource();
        assertNotNull(obj);
    }
}