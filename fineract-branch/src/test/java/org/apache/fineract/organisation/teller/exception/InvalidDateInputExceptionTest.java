package org.apache.fineract.organisation.teller.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidDateInputExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidDateInputException obj = new InvalidDateInputException(null, null);
        assertNotNull(obj);
    }
}