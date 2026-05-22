package org.apache.fineract.infrastructure.hooks.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookDeleteResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HookDeleteResponse obj = new HookDeleteResponse();
        assertNotNull(obj);
    }
}