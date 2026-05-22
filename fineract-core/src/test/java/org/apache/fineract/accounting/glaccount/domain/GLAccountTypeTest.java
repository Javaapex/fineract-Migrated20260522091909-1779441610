package org.apache.fineract.accounting.glaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountTypeTest {

    @Test
    @DisplayName("Test GLAccountType enum values")
    void testValues() throws Exception {
        GLAccountType[] vals = GLAccountType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (GLAccountType v : vals) {
            assertEquals(v, GLAccountType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (GLAccountType v : GLAccountType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (GLAccountType v : GLAccountType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromString")
    void test_fromString() throws Exception {
        for (GLAccountType v : GLAccountType.values()) {
            assertNotNull(v.fromString());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (GLAccountType v : GLAccountType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getMinValue")
    void test_getMinValue() throws Exception {
        for (GLAccountType v : GLAccountType.values()) {
            assertNotNull(v.getMinValue());
        }
    }
}