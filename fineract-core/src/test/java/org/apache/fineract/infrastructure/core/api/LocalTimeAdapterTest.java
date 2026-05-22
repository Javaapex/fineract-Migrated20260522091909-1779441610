package org.apache.fineract.infrastructure.core.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LocalTimeAdapterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LocalTimeAdapter obj = new LocalTimeAdapter();
        assertNotNull(obj);
    }
}