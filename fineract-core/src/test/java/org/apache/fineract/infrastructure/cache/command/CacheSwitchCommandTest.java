package org.apache.fineract.infrastructure.cache.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CacheSwitchCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CacheSwitchCommand obj = new CacheSwitchCommand();
        assertNotNull(obj);
    }
}