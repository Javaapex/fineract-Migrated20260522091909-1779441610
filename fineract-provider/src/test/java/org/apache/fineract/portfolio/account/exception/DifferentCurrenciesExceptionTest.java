package org.apache.fineract.portfolio.account.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DifferentCurrenciesExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DifferentCurrenciesException obj = new DifferentCurrenciesException(null, null);
        assertNotNull(obj);
    }
}