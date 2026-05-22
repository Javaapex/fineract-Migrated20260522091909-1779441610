package org.apache.fineract.portfolio.interestratechart.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestIncentiveAssemblerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestIncentiveAssembler obj = new InterestIncentiveAssembler();
        assertNotNull(obj);
    }
}