package org.apache.fineract.commands.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UnsupportedCommandExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UnsupportedCommandException obj = new UnsupportedCommandException(null);
        assertNotNull(obj);
        obj.getUnsupportedCommandName();
    }
}