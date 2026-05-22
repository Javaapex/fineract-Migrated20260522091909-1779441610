package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PreClosurePenalInterestOnTypeTest {

    @Test
    @DisplayName("Test PreClosurePenalInterestOnType enum values")
    void testValues() throws Exception {
        PreClosurePenalInterestOnType[] vals = PreClosurePenalInterestOnType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (PreClosurePenalInterestOnType v : vals) {
            assertEquals(v, PreClosurePenalInterestOnType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (PreClosurePenalInterestOnType v : PreClosurePenalInterestOnType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (PreClosurePenalInterestOnType v : PreClosurePenalInterestOnType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (PreClosurePenalInterestOnType v : PreClosurePenalInterestOnType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (PreClosurePenalInterestOnType v : PreClosurePenalInterestOnType.values()) {
            assertNotNull(v.integerValues());
        }
    }
}