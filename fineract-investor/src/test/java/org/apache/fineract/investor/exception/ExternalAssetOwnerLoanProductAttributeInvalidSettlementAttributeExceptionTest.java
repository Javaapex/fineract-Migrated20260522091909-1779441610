package org.apache.fineract.investor.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerLoanProductAttributeInvalidSettlementAttributeExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ExternalAssetOwnerLoanProductAttributeInvalidSettlementAttributeException obj = new ExternalAssetOwnerLoanProductAttributeInvalidSettlementAttributeException("test");
        assertNotNull(obj);
    }
}