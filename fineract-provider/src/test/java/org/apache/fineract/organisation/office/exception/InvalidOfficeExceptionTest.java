package org.apache.fineract.organisation.office.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidOfficeExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidOfficeException obj = new InvalidOfficeException(null, null, null, null);
        assertNotNull(obj);
    }
}