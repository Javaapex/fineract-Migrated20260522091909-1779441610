package org.apache.fineract.portfolio.delinquency.validator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyBucketParseAndValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DelinquencyBucketParseAndValidator obj = new DelinquencyBucketParseAndValidator();
        assertNotNull(obj);
    }
}