package org.apache.fineract.investor.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerLoanProductAttributeTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalAssetOwnerLoanProductAttribute obj = new ExternalAssetOwnerLoanProductAttribute();
        assertNotNull(obj);
    }
}