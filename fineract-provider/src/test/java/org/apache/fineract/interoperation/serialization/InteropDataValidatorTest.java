package org.apache.fineract.interoperation.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropDataValidator obj = new InteropDataValidator(null);
        assertNotNull(obj);
    }
}