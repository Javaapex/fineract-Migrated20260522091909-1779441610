package org.apache.fineract.command.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandIllegalArgumentExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CommandIllegalArgumentException obj = new CommandIllegalArgumentException(null, "test");
        assertNotNull(obj);
    }
}