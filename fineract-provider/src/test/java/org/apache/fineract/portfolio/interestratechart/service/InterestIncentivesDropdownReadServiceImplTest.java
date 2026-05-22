package org.apache.fineract.portfolio.interestratechart.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestIncentivesDropdownReadServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestIncentivesDropdownReadServiceImpl obj = new InterestIncentivesDropdownReadServiceImpl();
        assertNotNull(obj);
    }
}