package org.apache.fineract.infrastructure.core.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JodaMonthDayAdapterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JodaMonthDayAdapter obj = new JodaMonthDayAdapter();
        assertNotNull(obj);
    }
}