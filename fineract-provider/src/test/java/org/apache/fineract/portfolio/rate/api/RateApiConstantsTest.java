package org.apache.fineract.portfolio.rate.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RateApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(RateApiConstants.class);
        assertNotNull(RateApiConstants.approveUserIdParamName);
        assertNotNull(RateApiConstants.rate);
        assertNotNull(RateApiConstants.rateName);
        assertNotNull(RateApiConstants.ratePercentage);
        assertNotNull(RateApiConstants.rateProductApply);
    }
}