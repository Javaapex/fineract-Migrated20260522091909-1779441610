package org.apache.fineract.organisation.staff.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffUpdateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StaffUpdateCommand obj = new StaffUpdateCommand();
        assertNotNull(obj);
    }
}