package org.apache.fineract.infrastructure.hooks.event;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        HookEvent obj = new HookEvent(null, null, null, null);
        assertNotNull(obj);
    }
}