package org.apache.fineract.commands.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CommandNotFoundException obj = new CommandNotFoundException(null);
        assertNotNull(obj);
    }
}