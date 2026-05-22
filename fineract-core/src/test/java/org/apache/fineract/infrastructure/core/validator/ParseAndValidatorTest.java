package org.apache.fineract.infrastructure.core.validator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ParseAndValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ParseAndValidator obj = new ParseAndValidator();
        assertNotNull(obj);
    }
}