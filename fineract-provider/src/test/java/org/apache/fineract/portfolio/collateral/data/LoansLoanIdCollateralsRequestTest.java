package org.apache.fineract.portfolio.collateral.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoansLoanIdCollateralsRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoansLoanIdCollateralsRequest obj = new LoansLoanIdCollateralsRequest();
        assertNotNull(obj);
    }
}