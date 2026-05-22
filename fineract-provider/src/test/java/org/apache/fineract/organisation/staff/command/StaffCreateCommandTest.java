package org.apache.fineract.organisation.staff.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffCreateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StaffCreateCommand obj = new StaffCreateCommand();
        assertNotNull(obj);
    }
}