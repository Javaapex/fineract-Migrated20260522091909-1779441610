package org.apache.fineract.portfolio.rate.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RateRequest obj = new RateRequest();
        assertNotNull(obj);
    }
}