package org.apache.fineract.portfolio.delinquency.validator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyActionParametersTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(DelinquencyActionParameters.class);
        assertNotNull(DelinquencyActionParameters.ACTION);
        assertNotNull(DelinquencyActionParameters.START_DATE);
        assertNotNull(DelinquencyActionParameters.END_DATE);
        assertNotNull(DelinquencyActionParameters.DATE_FORMAT);
        assertNotNull(DelinquencyActionParameters.LOCALE);
    }
}