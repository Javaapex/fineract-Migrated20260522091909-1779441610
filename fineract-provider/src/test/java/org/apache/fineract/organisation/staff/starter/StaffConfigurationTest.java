package org.apache.fineract.organisation.staff.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StaffConfiguration obj = new StaffConfiguration();
        assertNotNull(obj);
    }
}