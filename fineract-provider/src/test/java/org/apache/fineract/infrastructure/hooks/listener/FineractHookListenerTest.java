package org.apache.fineract.infrastructure.hooks.listener;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractHookListenerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FineractHookListener obj = new FineractHookListener();
        assertNotNull(obj);
    }
}