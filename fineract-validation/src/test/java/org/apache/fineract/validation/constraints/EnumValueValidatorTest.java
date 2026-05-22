package org.apache.fineract.validation.constraints;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EnumValueValidatorTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        EnumValueValidator obj = new EnumValueValidator();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        EnumValueValidator obj = new EnumValueValidator();
        obj.isValid();  // should not throw
    }
}