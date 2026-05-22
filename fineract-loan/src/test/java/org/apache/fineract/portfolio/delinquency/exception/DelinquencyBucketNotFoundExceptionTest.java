package org.apache.fineract.portfolio.delinquency.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyBucketNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DelinquencyBucketNotFoundException obj = new DelinquencyBucketNotFoundException("test", "test", null);
        assertNotNull(obj);
    }
}