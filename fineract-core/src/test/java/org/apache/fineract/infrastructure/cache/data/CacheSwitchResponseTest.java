package org.apache.fineract.infrastructure.cache.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CacheSwitchResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CacheSwitchResponse obj = new CacheSwitchResponse();
        assertNotNull(obj);
    }
}