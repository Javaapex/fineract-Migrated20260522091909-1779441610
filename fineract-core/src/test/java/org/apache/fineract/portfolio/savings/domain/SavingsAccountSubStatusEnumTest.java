package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountSubStatusEnumTest {

    @Test
    @DisplayName("Test SavingsAccountSubStatusEnum enum values")
    void testValues() throws Exception {
        SavingsAccountSubStatusEnum[] vals = SavingsAccountSubStatusEnum.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SavingsAccountSubStatusEnum v : vals) {
            assertEquals(v, SavingsAccountSubStatusEnum.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (SavingsAccountSubStatusEnum v : SavingsAccountSubStatusEnum.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (SavingsAccountSubStatusEnum v : SavingsAccountSubStatusEnum.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test isSubStatusInactive")
    void test_isSubStatusInactive() throws Exception {
        for (SavingsAccountSubStatusEnum v : SavingsAccountSubStatusEnum.values()) {
            assertNotNull(v.isSubStatusInactive());
        }
    }

    @Test
    @DisplayName("Test isSubStatusDormant")
    void test_isSubStatusDormant() throws Exception {
        for (SavingsAccountSubStatusEnum v : SavingsAccountSubStatusEnum.values()) {
            assertNotNull(v.isSubStatusDormant());
        }
    }

    @Test
    @DisplayName("Test isSubStatusNone")
    void test_isSubStatusNone() throws Exception {
        for (SavingsAccountSubStatusEnum v : SavingsAccountSubStatusEnum.values()) {
            assertNotNull(v.isSubStatusNone());
        }
    }
}