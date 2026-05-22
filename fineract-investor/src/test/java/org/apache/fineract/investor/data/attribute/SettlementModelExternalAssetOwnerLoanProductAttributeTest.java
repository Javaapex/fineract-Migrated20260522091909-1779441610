package org.apache.fineract.investor.data.attribute;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SettlementModelExternalAssetOwnerLoanProductAttributeTest {

    @Test
    @DisplayName("Test SettlementModelExternalAssetOwnerLoanProductAttribute enum values")
    void testValues() throws Exception {
        SettlementModelExternalAssetOwnerLoanProductAttribute[] vals = SettlementModelExternalAssetOwnerLoanProductAttribute.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SettlementModelExternalAssetOwnerLoanProductAttribute v : vals) {
            assertEquals(v, SettlementModelExternalAssetOwnerLoanProductAttribute.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getAttributeKey")
    void test_getAttributeKey() throws Exception {
        for (SettlementModelExternalAssetOwnerLoanProductAttribute v : SettlementModelExternalAssetOwnerLoanProductAttribute.values()) {
            assertNotNull(v.getAttributeKey());
        }
    }

    @Test
    @DisplayName("Test getAttributeValue")
    void test_getAttributeValue() throws Exception {
        for (SettlementModelExternalAssetOwnerLoanProductAttribute v : SettlementModelExternalAssetOwnerLoanProductAttribute.values()) {
            assertNotNull(v.getAttributeValue());
        }
    }
}