package org.apache.fineract.cob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessStepCategoryTest {

    @Test
    @DisplayName("Test BusinessStepCategory enum values")
    void testValues() throws Exception {
        BusinessStepCategory[] vals = BusinessStepCategory.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (BusinessStepCategory v : vals) {
            assertEquals(v, BusinessStepCategory.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getCategoryName")
    void test_getCategoryName() throws Exception {
        for (BusinessStepCategory v : BusinessStepCategory.values()) {
            assertNotNull(v.getCategoryName());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (BusinessStepCategory v : BusinessStepCategory.values()) {
            assertNotNull(v.toString());
        }
    }
}