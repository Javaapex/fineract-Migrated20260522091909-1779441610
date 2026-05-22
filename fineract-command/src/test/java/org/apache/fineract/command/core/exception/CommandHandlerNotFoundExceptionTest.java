package org.apache.fineract.command.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandHandlerNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CommandHandlerNotFoundException obj = new CommandHandlerNotFoundException(null);
        assertNotNull(obj);
    }
}