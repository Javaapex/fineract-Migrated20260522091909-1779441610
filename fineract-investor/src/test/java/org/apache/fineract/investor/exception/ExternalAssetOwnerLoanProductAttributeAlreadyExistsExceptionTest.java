package org.apache.fineract.investor.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerLoanProductAttributeAlreadyExistsExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ExternalAssetOwnerLoanProductAttributeAlreadyExistsException obj = new ExternalAssetOwnerLoanProductAttributeAlreadyExistsException("test");
        assertNotNull(obj);
    }
}