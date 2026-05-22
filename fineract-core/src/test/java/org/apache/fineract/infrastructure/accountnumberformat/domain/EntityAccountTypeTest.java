package org.apache.fineract.infrastructure.accountnumberformat.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EntityAccountTypeTest {

    @Test
    @DisplayName("Test EntityAccountType enum values")
    void testValues() throws Exception {
        EntityAccountType[] vals = EntityAccountType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (EntityAccountType v : vals) {
            assertEquals(v, EntityAccountType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (EntityAccountType v : EntityAccountType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (EntityAccountType v : EntityAccountType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (EntityAccountType v : EntityAccountType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getMinValue")
    void test_getMinValue() throws Exception {
        for (EntityAccountType v : EntityAccountType.values()) {
            assertNotNull(v.getMinValue());
        }
    }

    @Test
    @DisplayName("Test getMaxValue")
    void test_getMaxValue() throws Exception {
        for (EntityAccountType v : EntityAccountType.values()) {
            assertNotNull(v.getMaxValue());
        }
    }
}