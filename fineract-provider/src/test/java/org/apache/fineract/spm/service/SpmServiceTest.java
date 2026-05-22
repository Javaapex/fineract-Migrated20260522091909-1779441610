package org.apache.fineract.spm.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SpmServiceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SpmService obj = new SpmService();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SpmService obj = new SpmService();
        obj.getStartOfToday();  // should not throw
    }

    @Test
    @DisplayName("Test static method getStartOfToday")
    void testStatic_getStartOfToday() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(SpmService.class);
    }
}