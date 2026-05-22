package org.apache.fineract.infrastructure.core.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LocalDateIntervalTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LocalDateInterval obj = new LocalDateInterval(null, null);
        assertNotNull(obj);
    }
}