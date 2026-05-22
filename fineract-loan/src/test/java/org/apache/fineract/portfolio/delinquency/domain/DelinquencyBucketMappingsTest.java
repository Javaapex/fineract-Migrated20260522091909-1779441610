package org.apache.fineract.portfolio.delinquency.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyBucketMappingsTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DelinquencyBucketMappings obj = new DelinquencyBucketMappings(null, null);
        assertNotNull(obj);
    }
}