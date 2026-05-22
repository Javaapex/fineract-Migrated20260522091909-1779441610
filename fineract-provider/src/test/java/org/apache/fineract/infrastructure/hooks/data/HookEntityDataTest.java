package org.apache.fineract.infrastructure.hooks.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookEntityDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HookEntityData obj = new HookEntityData();
        assertNotNull(obj);
    }
}