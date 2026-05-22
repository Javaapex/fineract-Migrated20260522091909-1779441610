package org.apache.fineract.investor.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CancelTransactionFromExternalAssetOwnerHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CancelTransactionFromExternalAssetOwnerHandler obj = new CancelTransactionFromExternalAssetOwnerHandler();
        assertNotNull(obj);
    }
}