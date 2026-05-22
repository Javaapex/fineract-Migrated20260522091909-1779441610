package org.apache.fineract.portfolio.delinquency.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(DelinquencyApiConstants.class);
        assertNotNull(DelinquencyApiConstants.NAME_PARAM_NAME);
        assertNotNull(DelinquencyApiConstants.BUCKET_TYPE_PARAM_NAME);
        assertNotNull(DelinquencyApiConstants.MINIMUM_PAYMENT_PERIOD_AND_RULE_PARAM_NAME);
        assertNotNull(DelinquencyApiConstants.FREQUENCY_PARAM_NAME);
        assertNotNull(DelinquencyApiConstants.FREQUENCY_TYPE_PARAM_NAME);
        assertNotNull(DelinquencyApiConstants.MINIMUM_PAYMENT_PARAM_NAME);
        assertNotNull(DelinquencyApiConstants.MINIMUM_PAYMENT_TYPE_PARAM_NAME);
        assertNotNull(DelinquencyApiConstants.CLASSIFICATION_PARAM_NAME);
        assertNotNull(DelinquencyApiConstants.RANGES_PARAM_NAME);
        assertNotNull(DelinquencyApiConstants.MINIMUMAGEDAYS_PARAM_NAME);
        assertNotNull(DelinquencyApiConstants.MAXIMUMAGEDAYS_PARAM_NAME);
        assertNotNull(DelinquencyApiConstants.LOCALE_PARAM_NAME);
    }
}