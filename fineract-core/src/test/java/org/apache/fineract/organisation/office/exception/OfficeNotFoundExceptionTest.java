package org.apache.fineract.organisation.office.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OfficeNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        OfficeNotFoundException obj = new OfficeNotFoundException(null);
        assertNotNull(obj);
    }
}