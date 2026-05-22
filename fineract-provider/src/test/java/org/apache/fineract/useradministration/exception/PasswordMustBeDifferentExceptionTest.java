package org.apache.fineract.useradministration.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PasswordMustBeDifferentExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PasswordMustBeDifferentException obj = new PasswordMustBeDifferentException();
        assertNotNull(obj);
    }
}