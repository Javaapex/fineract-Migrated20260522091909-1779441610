package org.apache.fineract.infrastructure.core.serialization.gson;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LocalDateAdapterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LocalDateAdapter obj = new LocalDateAdapter();
        assertNotNull(obj);
    }
}