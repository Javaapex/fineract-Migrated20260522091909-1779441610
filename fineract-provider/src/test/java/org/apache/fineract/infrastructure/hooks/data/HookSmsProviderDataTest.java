package org.apache.fineract.infrastructure.hooks.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookSmsProviderDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        HookSmsProviderData obj = new HookSmsProviderData(null);
        assertNotNull(obj);
    }
}