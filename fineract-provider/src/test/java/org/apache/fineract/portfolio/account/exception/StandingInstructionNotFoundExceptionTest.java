package org.apache.fineract.portfolio.account.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        StandingInstructionNotFoundException obj = new StandingInstructionNotFoundException(null);
        assertNotNull(obj);
    }
}