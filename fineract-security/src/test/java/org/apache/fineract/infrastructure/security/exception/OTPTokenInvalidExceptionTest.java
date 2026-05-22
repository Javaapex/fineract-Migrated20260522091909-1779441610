package org.apache.fineract.infrastructure.security.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OTPTokenInvalidExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OTPTokenInvalidException obj = new OTPTokenInvalidException();
        assertNotNull(obj);
    }
}