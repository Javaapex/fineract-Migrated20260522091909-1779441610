package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExceedingTrancheCountExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ExceedingTrancheCountException obj = new ExceedingTrancheCountException(null, null, null);
        assertNotNull(obj);
    }
}