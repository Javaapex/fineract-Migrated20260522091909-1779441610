package org.apache.fineract.infrastructure.cache.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CacheSwitchCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CacheSwitchCommandHandler obj = new CacheSwitchCommandHandler();
        assertNotNull(obj);
    }
}