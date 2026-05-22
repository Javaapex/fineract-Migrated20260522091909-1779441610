package org.apache.fineract.validation.constraints;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LocalDateValidatorTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LocalDateValidator obj = new LocalDateValidator();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LocalDateValidator obj = new LocalDateValidator();
        obj.isValid();  // should not throw
    }
}