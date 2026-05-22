package org.apache.fineract.portfolio.delinquency.validator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyRangeParseAndValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DelinquencyRangeParseAndValidator obj = new DelinquencyRangeParseAndValidator();
        assertNotNull(obj);
    }
}