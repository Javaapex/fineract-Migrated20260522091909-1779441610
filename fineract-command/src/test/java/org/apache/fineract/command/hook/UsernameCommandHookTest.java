package org.apache.fineract.command.hook;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UsernameCommandHookTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UsernameCommandHook obj = new UsernameCommandHook();
        assertNotNull(obj);
    }
}