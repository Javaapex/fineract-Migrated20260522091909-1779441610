package org.apache.fineract.investor.exception.exceptionmapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerInitiateTransferExceptionMapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalAssetOwnerInitiateTransferExceptionMapper obj = new ExternalAssetOwnerInitiateTransferExceptionMapper();
        assertNotNull(obj);
    }
}