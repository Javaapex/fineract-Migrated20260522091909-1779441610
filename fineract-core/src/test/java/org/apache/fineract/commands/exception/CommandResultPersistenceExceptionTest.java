package org.apache.fineract.commands.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandResultPersistenceExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CommandResultPersistenceException obj = new CommandResultPersistenceException("test", null);
        assertNotNull(obj);
    }
}