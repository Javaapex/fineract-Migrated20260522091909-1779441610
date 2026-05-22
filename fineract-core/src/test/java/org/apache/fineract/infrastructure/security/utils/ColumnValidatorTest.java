package org.apache.fineract.infrastructure.security.utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ColumnValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ColumnValidator obj = new ColumnValidator();
        assertNotNull(obj);
    }
}