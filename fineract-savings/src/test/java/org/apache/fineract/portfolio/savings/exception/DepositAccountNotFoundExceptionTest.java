package org.apache.fineract.portfolio.savings.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DepositAccountNotFoundException obj = new DepositAccountNotFoundException(null, null);
        assertNotNull(obj);
    }
}