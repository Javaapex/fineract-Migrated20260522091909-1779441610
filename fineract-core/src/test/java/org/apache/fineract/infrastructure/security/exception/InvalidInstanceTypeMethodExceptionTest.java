package org.apache.fineract.infrastructure.security.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidInstanceTypeMethodExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidInstanceTypeMethodException obj = new InvalidInstanceTypeMethodException(null);
        assertNotNull(obj);
    }
}