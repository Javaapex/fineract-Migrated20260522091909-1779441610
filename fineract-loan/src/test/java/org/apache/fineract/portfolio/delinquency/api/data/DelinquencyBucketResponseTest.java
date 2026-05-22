package org.apache.fineract.portfolio.delinquency.api.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyBucketResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DelinquencyBucketResponse obj = new DelinquencyBucketResponse();
        assertNotNull(obj);
    }
}