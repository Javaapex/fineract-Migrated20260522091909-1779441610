package org.apache.fineract.command.hook;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ServletHeadersCommandHookTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ServletHeadersCommandHook obj = new ServletHeadersCommandHook();
        assertNotNull(obj);
    }
}