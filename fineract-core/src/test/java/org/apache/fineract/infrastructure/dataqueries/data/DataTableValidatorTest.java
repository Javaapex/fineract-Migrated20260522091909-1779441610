package org.apache.fineract.infrastructure.dataqueries.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DataTableValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DataTableValidator obj = new DataTableValidator(null);
        assertNotNull(obj);
    }
}