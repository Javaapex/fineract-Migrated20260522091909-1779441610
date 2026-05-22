package org.apache.fineract.portfolio.rate.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RateReadServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RateReadServiceImpl obj = new RateReadServiceImpl();
        assertNotNull(obj);
    }
}