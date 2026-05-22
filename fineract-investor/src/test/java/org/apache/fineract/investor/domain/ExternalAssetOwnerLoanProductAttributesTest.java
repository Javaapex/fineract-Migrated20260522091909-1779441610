package org.apache.fineract.investor.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerLoanProductAttributesTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalAssetOwnerLoanProductAttributes obj = new ExternalAssetOwnerLoanProductAttributes();
        assertNotNull(obj);
    }
}