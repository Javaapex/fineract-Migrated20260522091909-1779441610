package org.apache.fineract.portfolio.delinquency.api.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyBucketTemplateResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DelinquencyBucketTemplateResponse obj = new DelinquencyBucketTemplateResponse();
        assertNotNull(obj);
    }
}