package org.apache.fineract.infrastructure.businessdate.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessDateTypeTest {

    @Test
    @DisplayName("Test BusinessDateType enum values")
    void testValues() throws Exception {
        BusinessDateType[] vals = BusinessDateType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (BusinessDateType v : vals) {
            assertEquals(v, BusinessDateType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getName")
    void test_getName() throws Exception {
        for (BusinessDateType v : BusinessDateType.values()) {
            assertNotNull(v.getName());
        }
    }
}