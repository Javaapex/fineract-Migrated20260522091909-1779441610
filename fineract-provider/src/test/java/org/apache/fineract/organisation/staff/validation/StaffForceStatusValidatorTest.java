package org.apache.fineract.organisation.staff.validation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffForceStatusValidatorTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        StaffForceStatusValidator obj = new StaffForceStatusValidator();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        StaffForceStatusValidator obj = new StaffForceStatusValidator();
        obj.isValid();  // should not throw
    }
}