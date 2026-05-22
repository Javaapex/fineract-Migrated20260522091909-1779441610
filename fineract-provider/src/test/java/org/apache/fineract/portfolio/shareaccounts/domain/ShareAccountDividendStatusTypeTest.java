package org.apache.fineract.portfolio.shareaccounts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountDividendStatusTypeTest {

    @Test
    @DisplayName("Test ShareAccountDividendStatusType enum values")
    void testValues() throws Exception {
        ShareAccountDividendStatusType[] vals = ShareAccountDividendStatusType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ShareAccountDividendStatusType v : vals) {
            assertEquals(v, ShareAccountDividendStatusType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (ShareAccountDividendStatusType v : ShareAccountDividendStatusType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ShareAccountDividendStatusType v : ShareAccountDividendStatusType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ShareAccountDividendStatusType v : ShareAccountDividendStatusType.values()) {
            assertNotNull(v.getCode());
        }
    }
}