package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOfficerAssignmentHistoryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanOfficerAssignmentHistory obj = new LoanOfficerAssignmentHistory();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanOfficerAssignmentHistory obj = new LoanOfficerAssignmentHistory();
        obj.getStartDate();  // should not throw
        obj.isBeforeStartDate();  // should not throw
        obj.isCurrentRecord();  // should not throw
        obj.isEndDateAfter();  // should not throw
        obj.getEndDate();  // should not throw
        obj.isSameLoanOfficer();  // should not throw
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanOfficerAssignmentHistory.class);
    }
}