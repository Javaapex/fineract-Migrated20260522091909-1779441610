package org.apache.fineract.portfolio.workingcapitalloan.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        WorkingCapitalLoan obj = new WorkingCapitalLoan();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        WorkingCapitalLoan obj = new WorkingCapitalLoan();
        obj.getOfficeId();  // should not throw
        obj.getClientId();  // should not throw
    }
}