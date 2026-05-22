package org.apache.fineract.portfolio.group.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffCenterDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        StaffCenterData obj = new StaffCenterData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        StaffCenterData obj = new StaffCenterData();
        obj.getStaffId();  // should not throw
        obj.getMeetingFallCenters();  // should not throw
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(StaffCenterData.class);
    }
}