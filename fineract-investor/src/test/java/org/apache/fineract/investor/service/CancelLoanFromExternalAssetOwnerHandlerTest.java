package org.apache.fineract.investor.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CancelLoanFromExternalAssetOwnerHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CancelLoanFromExternalAssetOwnerHandler obj = new CancelLoanFromExternalAssetOwnerHandler();
        assertNotNull(obj);
    }
}