package org.apache.fineract.portfolio.interestratechart.incentive;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IncentiveDTOTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        IncentiveDTO obj = new IncentiveDTO(null, null, null);
        assertNotNull(obj);
    }
}