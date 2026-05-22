package org.apache.fineract.portfolio.floatingrates.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FloatingRateDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FloatingRateData obj = new FloatingRateData(1L, "test", true, true, "test", null, "test", null, new java.util.ArrayList<>(), new java.util.ArrayList<>());
        assertNotNull(obj);
        obj.hashCode();
    }
}