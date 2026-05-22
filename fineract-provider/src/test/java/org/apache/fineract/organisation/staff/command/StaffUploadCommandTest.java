package org.apache.fineract.organisation.staff.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffUploadCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StaffUploadCommand obj = new StaffUploadCommand();
        assertNotNull(obj);
    }
}