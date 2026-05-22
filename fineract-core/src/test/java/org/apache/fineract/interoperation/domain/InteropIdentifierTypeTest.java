package org.apache.fineract.interoperation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropIdentifierTypeTest {

    @Test
    @DisplayName("Test InteropIdentifierType enum values")
    void testValues() throws Exception {
        InteropIdentifierType[] vals = InteropIdentifierType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InteropIdentifierType v : vals) {
            assertEquals(v, InteropIdentifierType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test resolveName")
    void test_resolveName() throws Exception {
        for (InteropIdentifierType v : InteropIdentifierType.values()) {
            assertNotNull(v.resolveName());
        }
    }

    @Test
    @DisplayName("Test toStringEnumOptionData")
    void test_toStringEnumOptionData() throws Exception {
        for (InteropIdentifierType v : InteropIdentifierType.values()) {
            assertNotNull(v.toStringEnumOptionData());
        }
    }
}