package org.apache.fineract.portfolio.delinquency.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyBucketAgesOverlapedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DelinquencyBucketAgesOverlapedException obj = new DelinquencyBucketAgesOverlapedException(null, null);
        assertNotNull(obj);
    }
}