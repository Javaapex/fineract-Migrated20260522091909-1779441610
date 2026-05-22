package org.apache.fineract.infrastructure.cache;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CacheApiConstantsTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CacheApiConstants obj = new CacheApiConstants();
        assertNotNull(obj);
    }
}