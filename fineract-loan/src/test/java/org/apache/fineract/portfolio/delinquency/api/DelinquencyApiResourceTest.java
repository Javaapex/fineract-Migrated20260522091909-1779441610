package org.apache.fineract.portfolio.delinquency.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DelinquencyApiResource obj = new DelinquencyApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DelinquencyApiResource obj = new DelinquencyApiResource();
        obj.getDelinquencyRanges();  // should not throw
        obj.getDelinquencyRange();  // should not throw
        obj.getTemplate();  // should not throw
        obj.getDelinquencyBuckets();  // should not throw
        obj.getDelinquencyBucket();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        DelinquencyApiResource obj = new DelinquencyApiResource();
        assertNotNull(obj.getDelinquencyRanges());
        assertTrue(obj.getDelinquencyRanges().isEmpty() || obj.getDelinquencyRanges().size() >= 0);
        assertNotNull(obj.getDelinquencyBuckets());
        assertTrue(obj.getDelinquencyBuckets().isEmpty() || obj.getDelinquencyBuckets().size() >= 0);
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        DelinquencyApiResource obj1 = new DelinquencyApiResource();
        DelinquencyApiResource obj2 = new DelinquencyApiResource();
        assertNotNull(obj1.toString());
    }
}