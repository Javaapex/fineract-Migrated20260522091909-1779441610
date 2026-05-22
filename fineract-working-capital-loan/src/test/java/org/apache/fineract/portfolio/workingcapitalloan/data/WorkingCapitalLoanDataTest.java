package org.apache.fineract.portfolio.workingcapitalloan.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanData obj = new WorkingCapitalLoanData();
        assertNotNull(obj);
    }
}