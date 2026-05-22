package org.apache.fineract.investor.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerLoanProductAttributesApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ExternalAssetOwnerLoanProductAttributesApiConstants.class);
        assertNotNull(ExternalAssetOwnerLoanProductAttributesApiConstants.loanProductIdParamName);
        assertNotNull(ExternalAssetOwnerLoanProductAttributesApiConstants.attributeKeyParamName);
        assertNotNull(ExternalAssetOwnerLoanProductAttributesApiConstants.attributeValueParamName);
        assertNotNull(ExternalAssetOwnerLoanProductAttributesApiConstants.id);
    }
}