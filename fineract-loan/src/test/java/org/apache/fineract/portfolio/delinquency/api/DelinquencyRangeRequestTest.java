package org.apache.fineract.portfolio.delinquency.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyRangeRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DelinquencyRangeRequest obj = new DelinquencyRangeRequest();
        assertNotNull(obj);
    }
}