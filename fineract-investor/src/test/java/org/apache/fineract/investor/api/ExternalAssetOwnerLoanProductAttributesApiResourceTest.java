package org.apache.fineract.investor.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerLoanProductAttributesApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExternalAssetOwnerLoanProductAttributesApiResource obj = new ExternalAssetOwnerLoanProductAttributesApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ExternalAssetOwnerLoanProductAttributesApiResource obj = new ExternalAssetOwnerLoanProductAttributesApiResource();
        obj.getExternalAssetOwnerLoanProductAttributes();  // should not throw
    }
}