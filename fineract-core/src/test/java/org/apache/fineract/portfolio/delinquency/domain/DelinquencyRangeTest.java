package org.apache.fineract.portfolio.delinquency.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyRangeTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DelinquencyRange obj = new DelinquencyRange(null, null, 1);
        assertNotNull(obj);
    }
}