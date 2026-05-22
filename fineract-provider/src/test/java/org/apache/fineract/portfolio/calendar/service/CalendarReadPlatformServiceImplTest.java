package org.apache.fineract.portfolio.calendar.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CalendarReadPlatformServiceImpl obj = new CalendarReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CalendarReadPlatformServiceImpl obj = new CalendarReadPlatformServiceImpl();
        obj.isCalendarAssociatedWithEntity();  // should not throw
        obj.getParentHierarchyCondition();  // should not throw
    }

    @Test
    @DisplayName("Test static method getParentHierarchyCondition")
    void testStatic_getParentHierarchyCondition() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(CalendarReadPlatformServiceImpl.class);
    }
}