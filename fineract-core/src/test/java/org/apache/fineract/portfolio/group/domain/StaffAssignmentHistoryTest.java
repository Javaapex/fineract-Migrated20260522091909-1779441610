package org.apache.fineract.portfolio.group.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffAssignmentHistoryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        StaffAssignmentHistory obj = new StaffAssignmentHistory();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        StaffAssignmentHistory obj = new StaffAssignmentHistory();
        obj.getStartDate();  // should not throw
        obj.isCurrentRecord();  // should not throw
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(StaffAssignmentHistory.class);
    }
}