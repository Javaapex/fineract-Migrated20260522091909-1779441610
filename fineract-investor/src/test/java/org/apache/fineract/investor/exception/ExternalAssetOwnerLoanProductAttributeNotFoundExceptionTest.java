package org.apache.fineract.investor.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerLoanProductAttributeNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ExternalAssetOwnerLoanProductAttributeNotFoundException obj = new ExternalAssetOwnerLoanProductAttributeNotFoundException(null);
        assertNotNull(obj);
    }
}