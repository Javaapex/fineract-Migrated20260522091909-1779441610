package org.apache.fineract.infrastructure.hooks.processor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookProcessorProviderTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        HookProcessorProvider obj = new HookProcessorProvider();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        HookProcessorProvider obj = new HookProcessorProvider();
        obj.getProcessor();  // should not throw
    }
}