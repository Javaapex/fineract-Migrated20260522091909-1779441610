package org.apache.fineract.portfolio.shareaccounts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PurchasedSharesStatusTypeTest {

    @Test
    @DisplayName("Test PurchasedSharesStatusType enum values")
    void testValues() throws Exception {
        PurchasedSharesStatusType[] vals = PurchasedSharesStatusType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (PurchasedSharesStatusType v : vals) {
            assertEquals(v, PurchasedSharesStatusType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (PurchasedSharesStatusType v : PurchasedSharesStatusType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (PurchasedSharesStatusType v : PurchasedSharesStatusType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (PurchasedSharesStatusType v : PurchasedSharesStatusType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isApproved")
    void test_isApproved() throws Exception {
        for (PurchasedSharesStatusType v : PurchasedSharesStatusType.values()) {
            assertNotNull(v.isApproved());
        }
    }

    @Test
    @DisplayName("Test isRejected")
    void test_isRejected() throws Exception {
        for (PurchasedSharesStatusType v : PurchasedSharesStatusType.values()) {
            assertNotNull(v.isRejected());
        }
    }
}