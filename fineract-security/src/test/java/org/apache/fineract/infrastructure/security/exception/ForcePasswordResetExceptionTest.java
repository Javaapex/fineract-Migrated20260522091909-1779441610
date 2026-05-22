package org.apache.fineract.infrastructure.security.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ForcePasswordResetExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ForcePasswordResetException obj = new ForcePasswordResetException();
        assertNotNull(obj);
    }
}