package org.apache.fineract.command.hook;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TimestampCommandHookTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TimestampCommandHook obj = new TimestampCommandHook();
        assertNotNull(obj);
    }
}