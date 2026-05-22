package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountStatusTypeTest {

    @Test
    @DisplayName("Test SavingsAccountStatusType enum values")
    void testValues() throws Exception {
        SavingsAccountStatusType[] vals = SavingsAccountStatusType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SavingsAccountStatusType v : vals) {
            assertEquals(v, SavingsAccountStatusType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (SavingsAccountStatusType v : SavingsAccountStatusType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (SavingsAccountStatusType v : SavingsAccountStatusType.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test isSubmittedAndPendingApproval")
    void test_isSubmittedAndPendingApproval() throws Exception {
        for (SavingsAccountStatusType v : SavingsAccountStatusType.values()) {
            assertNotNull(v.isSubmittedAndPendingApproval());
        }
    }

    @Test
    @DisplayName("Test isApproved")
    void test_isApproved() throws Exception {
        for (SavingsAccountStatusType v : SavingsAccountStatusType.values()) {
            assertNotNull(v.isApproved());
        }
    }

    @Test
    @DisplayName("Test isRejected")
    void test_isRejected() throws Exception {
        for (SavingsAccountStatusType v : SavingsAccountStatusType.values()) {
            assertNotNull(v.isRejected());
        }
    }
}