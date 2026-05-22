package org.apache.fineract.infrastructure.hooks.event;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookEventSourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HookEventSource obj = new HookEventSource();
        assertNotNull(obj);
    }
}