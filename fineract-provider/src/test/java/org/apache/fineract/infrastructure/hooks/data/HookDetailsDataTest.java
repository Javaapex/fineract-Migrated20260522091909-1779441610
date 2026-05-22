package org.apache.fineract.infrastructure.hooks.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookDetailsDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HookDetailsData obj = new HookDetailsData();
        assertNotNull(obj);
    }
}