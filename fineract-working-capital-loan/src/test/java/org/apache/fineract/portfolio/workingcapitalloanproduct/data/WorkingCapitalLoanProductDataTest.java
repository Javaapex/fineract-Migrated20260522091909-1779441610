package org.apache.fineract.portfolio.workingcapitalloanproduct.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanProductDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanProductData obj = new WorkingCapitalLoanProductData();
        assertNotNull(obj);
    }
}