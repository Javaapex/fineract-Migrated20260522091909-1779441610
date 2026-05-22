package org.apache.fineract.portfolio.client.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ClientApiConstants.class);
        assertNotNull(ClientApiConstants.CLIENT_RESOURCE_NAME);
        assertNotNull(ClientApiConstants.CLIENT_CHARGES_RESOURCE_NAME);
        assertNotNull(ClientApiConstants.CLIENT_CHARGE_ACTION_CREATE);
        assertNotNull(ClientApiConstants.CLIENT_CHARGE_ACTION_DELETE);
        assertNotNull(ClientApiConstants.CLIENT_CHARGE_ACTION_WAIVE);
        assertNotNull(ClientApiConstants.CLIENT_CHARGE_ACTION_PAY);
        assertNotNull(ClientApiConstants.CLIENT_CHARGE_QUERY_PARAM_STATUS);
        assertNotNull(ClientApiConstants.CLIENT_CHARGE_QUERY_PARAM_STATUS_VALUE_ALL);
        assertNotNull(ClientApiConstants.CLIENT_CHARGE_QUERY_PARAM_STATUS_VALUE_ACTIVE);
        assertNotNull(ClientApiConstants.CLIENT_CHARGE_QUERY_PARAM_STATUS_VALUE_INACTIVE);
        assertNotNull(ClientApiConstants.CLIENT_CHARGE_ASSOCIATIONS_TRANSACTIONS);
        assertNotNull(ClientApiConstants.CLIENT_TRANSACTION_ACTION_READ);
        assertNotNull(ClientApiConstants.CLIENT_TRANSACTION_ACTION_UNDO);
        assertNotNull(ClientApiConstants.CLIENT_CHARGE_COMMAND_WAIVE_CHARGE);
        assertNotNull(ClientApiConstants.CLIENT_CHARGE_COMMAND_PAY_CHARGE);
        assertNotNull(ClientApiConstants.CLIENT_TRANSACTION_COMMAND_UNDO);
        assertNotNull(ClientApiConstants.CLIENT_CLOSURE_REASON);
        assertNotNull(ClientApiConstants.CLIENT_ACTION_REASON);
        assertNotNull(ClientApiConstants.CLIENT_REJECT_REASON);
        assertNotNull(ClientApiConstants.CLIENT_WITHDRAW_REASON);
    }
}