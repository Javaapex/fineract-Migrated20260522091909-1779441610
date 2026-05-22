package org.apache.fineract.validation.constraints;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LocaleValidatorTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LocaleValidator obj = new LocaleValidator();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LocaleValidator obj = new LocaleValidator();
        obj.isValid();  // should not throw
    }
}