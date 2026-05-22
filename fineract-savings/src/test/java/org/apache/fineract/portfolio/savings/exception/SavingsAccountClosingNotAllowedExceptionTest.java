package org.apache.fineract.portfolio.savings.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountClosingNotAllowedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountClosingNotAllowedException obj = new SavingsAccountClosingNotAllowedException(null, null, null);
        assertNotNull(obj);
    }
}