package org.apache.fineract.portfolio.floatingrates.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FloatingRatesApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FloatingRatesApiResource obj = new FloatingRatesApiResource();
        assertNotNull(obj);
    }
}