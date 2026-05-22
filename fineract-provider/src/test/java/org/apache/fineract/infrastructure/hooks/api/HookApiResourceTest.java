package org.apache.fineract.infrastructure.hooks.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HookApiResource obj = new HookApiResource();
        assertNotNull(obj);
    }
}