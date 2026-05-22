package org.apache.fineract.infrastructure.codes.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SystemDefinedCodeCannotBeChangedExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SystemDefinedCodeCannotBeChangedException obj = new SystemDefinedCodeCannotBeChangedException();
        assertNotNull(obj);
    }
}