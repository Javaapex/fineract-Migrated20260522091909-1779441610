package org.apache.fineract.portfolio.group.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidGroupStateTransitionExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidGroupStateTransitionException obj = new InvalidGroupStateTransitionException(null, null, null, null, null);
        assertNotNull(obj);
    }
}