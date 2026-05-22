package org.apache.fineract.portfolio.workingcapitalloan.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanDisbursementDetailsTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanDisbursementDetails obj = new WorkingCapitalLoanDisbursementDetails();
        assertNotNull(obj);
    }
}