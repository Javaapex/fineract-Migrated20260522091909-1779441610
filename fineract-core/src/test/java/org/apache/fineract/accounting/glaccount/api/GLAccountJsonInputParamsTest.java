package org.apache.fineract.accounting.glaccount.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountJsonInputParamsTest {

    @Test
    @DisplayName("Test GLAccountJsonInputParams enum values")
    void testValues() throws Exception {
        GLAccountJsonInputParams[] vals = GLAccountJsonInputParams.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (GLAccountJsonInputParams v : vals) {
            assertEquals(v, GLAccountJsonInputParams.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getAllValues")
    void test_getAllValues() throws Exception {
        for (GLAccountJsonInputParams v : GLAccountJsonInputParams.values()) {
            assertNotNull(v.getAllValues());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (GLAccountJsonInputParams v : GLAccountJsonInputParams.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (GLAccountJsonInputParams v : GLAccountJsonInputParams.values()) {
            assertNotNull(v.getValue());
        }
    }
}