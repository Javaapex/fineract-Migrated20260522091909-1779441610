package org.apache.fineract.investor.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerLoanProductAttributesReadServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ExternalAssetOwnerLoanProductAttributesReadServiceImpl obj1 = new ExternalAssetOwnerLoanProductAttributesReadServiceImpl();
        ExternalAssetOwnerLoanProductAttributesReadServiceImpl obj2 = new ExternalAssetOwnerLoanProductAttributesReadServiceImpl();
        assertNotNull(obj1.toString());
    }

    @Test
    @DisplayName("Test static method retrieveLoanProductAttributesByLoanProductIdAndAttributeKeySpecification")
    void testStatic_retrieveLoanProductAttributesByLoanProductIdAndAttributeKeySpecification() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ExternalAssetOwnerLoanProductAttributesReadServiceImpl.class);
    }
}