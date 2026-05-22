package org.apache.fineract.investor.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalTransferRequestParametersTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ExternalTransferRequestParameters.class);
        assertNotNull(ExternalTransferRequestParameters.SETTLEMENT_DATE);
        assertNotNull(ExternalTransferRequestParameters.OWNER_EXTERNAL_ID);
        assertNotNull(ExternalTransferRequestParameters.TRANSFER_EXTERNAL_ID);
        assertNotNull(ExternalTransferRequestParameters.TRANSFER_EXTERNAL_GROUP_ID);
        assertNotNull(ExternalTransferRequestParameters.PURCHASE_PRICE_RATIO);
        assertNotNull(ExternalTransferRequestParameters.DATEFORMAT);
        assertNotNull(ExternalTransferRequestParameters.LOCALE);
    }
}