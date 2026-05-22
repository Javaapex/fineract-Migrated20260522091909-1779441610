package org.apache.fineract.adhocquery.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdHocJsonInputParamsTest {

    @Test
    @DisplayName("Test AdHocJsonInputParams enum values")
    void testValues() throws Exception {
        AdHocJsonInputParams[] vals = AdHocJsonInputParams.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (AdHocJsonInputParams v : vals) {
            assertEquals(v, AdHocJsonInputParams.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getAllValues")
    void test_getAllValues() throws Exception {
        for (AdHocJsonInputParams v : AdHocJsonInputParams.values()) {
            assertNotNull(v.getAllValues());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (AdHocJsonInputParams v : AdHocJsonInputParams.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (AdHocJsonInputParams v : AdHocJsonInputParams.values()) {
            assertNotNull(v.getValue());
        }
    }
}