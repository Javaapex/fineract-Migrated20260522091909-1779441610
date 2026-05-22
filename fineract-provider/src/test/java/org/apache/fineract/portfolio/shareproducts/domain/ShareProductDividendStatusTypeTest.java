package org.apache.fineract.portfolio.shareproducts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductDividendStatusTypeTest {

    @Test
    @DisplayName("Test ShareProductDividendStatusType enum values")
    void testValues() throws Exception {
        ShareProductDividendStatusType[] vals = ShareProductDividendStatusType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ShareProductDividendStatusType v : vals) {
            assertEquals(v, ShareProductDividendStatusType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (ShareProductDividendStatusType v : ShareProductDividendStatusType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ShareProductDividendStatusType v : ShareProductDividendStatusType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ShareProductDividendStatusType v : ShareProductDividendStatusType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isApproved")
    void test_isApproved() throws Exception {
        for (ShareProductDividendStatusType v : ShareProductDividendStatusType.values()) {
            assertNotNull(v.isApproved());
        }
    }
}