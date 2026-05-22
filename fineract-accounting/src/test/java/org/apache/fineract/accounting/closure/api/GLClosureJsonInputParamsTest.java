package org.apache.fineract.accounting.closure.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLClosureJsonInputParamsTest {

    @Test
    @DisplayName("Test GLClosureJsonInputParams enum values")
    void testValues() throws Exception {
        GLClosureJsonInputParams[] vals = GLClosureJsonInputParams.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (GLClosureJsonInputParams v : vals) {
            assertEquals(v, GLClosureJsonInputParams.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getAllValues")
    void test_getAllValues() throws Exception {
        for (GLClosureJsonInputParams v : GLClosureJsonInputParams.values()) {
            assertNotNull(v.getAllValues());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (GLClosureJsonInputParams v : GLClosureJsonInputParams.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (GLClosureJsonInputParams v : GLClosureJsonInputParams.values()) {
            assertNotNull(v.getValue());
        }
    }
}