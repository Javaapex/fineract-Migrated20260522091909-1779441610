package org.apache.fineract.portfolio.delinquency.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyBucketRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DelinquencyBucketRequest obj = new DelinquencyBucketRequest();
        assertNotNull(obj);
    }
}