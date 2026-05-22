package org.apache.fineract.portfolio.client.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientApiCollectionConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ClientApiCollectionConstants.class);
        assertNotNull(ClientApiCollectionConstants.CLIENT_CREATE_REQUEST_DATA_PARAMETERS);
        assertNotNull(ClientApiCollectionConstants.CLIENT_NON_PERSON_CREATE_REQUEST_DATA_PARAMETERS);
        assertNotNull(ClientApiCollectionConstants.CLIENT_UPDATE_REQUEST_DATA_PARAMETERS);
        assertNotNull(ClientApiCollectionConstants.CLIENT_NON_PERSON_UPDATE_REQUEST_DATA_PARAMETERS);
        assertNotNull(ClientApiCollectionConstants.ACTIVATION_REQUEST_DATA_PARAMETERS);
        assertNotNull(ClientApiCollectionConstants.REACTIVATION_REQUEST_DATA_PARAMETERS);
        assertNotNull(ClientApiCollectionConstants.CLIENT_CLOSE_REQUEST_DATA_PARAMETERS);
        assertNotNull(ClientApiCollectionConstants.CLIENT_REJECT_DATA_PARAMETERS);
        assertNotNull(ClientApiCollectionConstants.CLIENT_WITHDRAW_DATA_PARAMETERS);
        assertNotNull(ClientApiCollectionConstants.UNDOREJECTION_REQUEST_DATA_PARAMETERS);
        assertNotNull(ClientApiCollectionConstants.UNDOWITHDRAWN_REQUEST_DATA_PARAMETERS);
        assertNotNull(ClientApiCollectionConstants.CLIENT_CHARGES_ADD_REQUEST_DATA_PARAMETERS);
        assertNotNull(ClientApiCollectionConstants.CLIENT_CHARGES_PAY_CHARGE_REQUEST_DATA_PARAMETERS);
    }
}