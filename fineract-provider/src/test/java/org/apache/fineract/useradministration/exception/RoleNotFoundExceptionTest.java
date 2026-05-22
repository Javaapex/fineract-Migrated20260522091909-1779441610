package org.apache.fineract.useradministration.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RoleNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RoleNotFoundException obj = new RoleNotFoundException(null);
        assertNotNull(obj);
    }
}