package org.apache.fineract.organisation.staff.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffRoleExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        StaffRoleException obj = new StaffRoleException(null, null);
        assertNotNull(obj);
    }
}