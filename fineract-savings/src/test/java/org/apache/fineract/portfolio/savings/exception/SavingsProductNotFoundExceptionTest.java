package org.apache.fineract.portfolio.savings.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsProductNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsProductNotFoundException obj = new SavingsProductNotFoundException(null);
        assertNotNull(obj);
    }
}