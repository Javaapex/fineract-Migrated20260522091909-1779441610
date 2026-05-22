package org.apache.fineract.portfolio.client.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidClientStateTransitionExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidClientStateTransitionException obj = new InvalidClientStateTransitionException(null, null, null, null);
        assertNotNull(obj);
    }
}