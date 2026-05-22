package org.apache.fineract.infrastructure.hooks.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookCreateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HookCreateCommandHandler obj = new HookCreateCommandHandler();
        assertNotNull(obj);
    }
}