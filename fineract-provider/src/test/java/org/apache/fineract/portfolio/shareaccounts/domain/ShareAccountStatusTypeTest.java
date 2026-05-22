package org.apache.fineract.portfolio.shareaccounts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountStatusTypeTest {

    @Test
    @DisplayName("Test ShareAccountStatusType enum values")
    void testValues() throws Exception {
        ShareAccountStatusType[] vals = ShareAccountStatusType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ShareAccountStatusType v : vals) {
            assertEquals(v, ShareAccountStatusType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (ShareAccountStatusType v : ShareAccountStatusType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (ShareAccountStatusType v : ShareAccountStatusType.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ShareAccountStatusType v : ShareAccountStatusType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ShareAccountStatusType v : ShareAccountStatusType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isSubmittedAndPendingApproval")
    void test_isSubmittedAndPendingApproval() throws Exception {
        for (ShareAccountStatusType v : ShareAccountStatusType.values()) {
            assertNotNull(v.isSubmittedAndPendingApproval());
        }
    }
}