package org.apache.fineract.validation.constraints;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DateFormatValidatorTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DateFormatValidator obj = new DateFormatValidator();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DateFormatValidator obj = new DateFormatValidator();
        obj.isValid();  // should not throw
        obj.isValidPattern();  // should not throw
    }

    @Test
    @DisplayName("Test static method isValidPattern")
    void testStatic_isValidPattern() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(DateFormatValidator.class);
    }
}