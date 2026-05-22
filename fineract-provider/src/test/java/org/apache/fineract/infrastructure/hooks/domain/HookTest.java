package org.apache.fineract.infrastructure.hooks.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        Hook obj = new Hook();
        assertNotNull(obj);
    }
}