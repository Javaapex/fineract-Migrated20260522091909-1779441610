package org.apache.fineract.infrastructure.hooks.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HookData obj = new HookData();
        assertNotNull(obj);
    }
}