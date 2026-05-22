package org.apache.fineract.interoperation.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropKycDataNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropKycDataNotFoundException obj = new InteropKycDataNotFoundException(1L, null);
        assertNotNull(obj);
    }
}