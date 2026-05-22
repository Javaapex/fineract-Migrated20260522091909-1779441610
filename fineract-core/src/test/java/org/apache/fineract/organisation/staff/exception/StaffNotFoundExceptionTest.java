package org.apache.fineract.organisation.staff.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        StaffNotFoundException obj = new StaffNotFoundException(null);
        assertNotNull(obj);
    }
}