package org.apache.fineract.infrastructure.core.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LocalDateTimeAdapterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LocalDateTimeAdapter obj = new LocalDateTimeAdapter();
        assertNotNull(obj);
    }
}