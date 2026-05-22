package org.apache.fineract.portfolio.interestratechart.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestIncentiveDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InterestIncentiveDataValidator obj = new InterestIncentiveDataValidator(null);
        assertNotNull(obj);
    }
}