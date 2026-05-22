package org.apache.fineract.portfolio.delinquency.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyBucketDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DelinquencyBucketData obj = new DelinquencyBucketData();
        assertNotNull(obj);
    }
}