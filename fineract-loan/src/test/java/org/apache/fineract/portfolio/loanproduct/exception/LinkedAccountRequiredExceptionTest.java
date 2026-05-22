package org.apache.fineract.portfolio.loanproduct.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LinkedAccountRequiredExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LinkedAccountRequiredException obj = new LinkedAccountRequiredException(null, null, null);
        assertNotNull(obj);
    }
}