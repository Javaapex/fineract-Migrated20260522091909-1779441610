package org.apache.fineract.accounting.glaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountUsageTest {

    @Test
    @DisplayName("Test GLAccountUsage enum values")
    void testValues() throws Exception {
        GLAccountUsage[] vals = GLAccountUsage.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (GLAccountUsage v : vals) {
            assertEquals(v, GLAccountUsage.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (GLAccountUsage v : GLAccountUsage.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (GLAccountUsage v : GLAccountUsage.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (GLAccountUsage v : GLAccountUsage.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getMinValue")
    void test_getMinValue() throws Exception {
        for (GLAccountUsage v : GLAccountUsage.values()) {
            assertNotNull(v.getMinValue());
        }
    }

    @Test
    @DisplayName("Test getMaxValue")
    void test_getMaxValue() throws Exception {
        for (GLAccountUsage v : GLAccountUsage.values()) {
            assertNotNull(v.getMaxValue());
        }
    }
}