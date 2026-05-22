package org.apache.fineract.useradministration.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UsernameAlreadyExistsExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UsernameAlreadyExistsException obj = new UsernameAlreadyExistsException(null);
        assertNotNull(obj);
    }
}