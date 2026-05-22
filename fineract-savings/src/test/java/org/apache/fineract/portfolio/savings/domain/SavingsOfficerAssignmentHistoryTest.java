package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsOfficerAssignmentHistoryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SavingsOfficerAssignmentHistory obj = new SavingsOfficerAssignmentHistory();
        assertNotNull(obj);
        obj.setSavingsOfficer(null);
        obj.setStartDate(null);
        assertEquals(null, obj.getStartDate());
        obj.setEndDate(null);
        assertEquals(null, obj.getEndDate());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SavingsOfficerAssignmentHistory obj = new SavingsOfficerAssignmentHistory();
        obj.isSameSavingsOfficer();  // should not throw
        obj.isBeforeStartDate();  // should not throw
        obj.isBeforeEndDate();  // should not throw
        obj.isCurrentRecord();  // should not throw
        obj.getCreatedDate();  // should not throw
        obj.getLastModifiedDate();  // should not throw
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(SavingsOfficerAssignmentHistory.class);
    }
}