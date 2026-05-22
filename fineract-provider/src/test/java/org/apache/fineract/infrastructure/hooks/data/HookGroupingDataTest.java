package org.apache.fineract.infrastructure.hooks.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookGroupingDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HookGroupingData obj = new HookGroupingData();
        assertNotNull(obj);
    }
}