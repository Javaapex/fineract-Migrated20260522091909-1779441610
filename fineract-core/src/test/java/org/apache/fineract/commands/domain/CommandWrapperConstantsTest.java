package org.apache.fineract.commands.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandWrapperConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(CommandWrapperConstants.class);
        assertNotNull(CommandWrapperConstants.ACTION_CREATE);
        assertNotNull(CommandWrapperConstants.ACTION_UPDATE);
        assertNotNull(CommandWrapperConstants.ACTION_DELETE);
        assertNotNull(CommandWrapperConstants.ACTION_GET);
        assertNotNull(CommandWrapperConstants.ACTION_SAVE);
        assertNotNull(CommandWrapperConstants.ACTION_PERMISSIONS);
        assertNotNull(CommandWrapperConstants.ACTION_CHANGEPWD);
        assertNotNull(CommandWrapperConstants.ACTION_RECOVERGUARANTEES);
        assertNotNull(CommandWrapperConstants.ACTION_APPROVE);
        assertNotNull(CommandWrapperConstants.ACTION_REJECT);
        assertNotNull(CommandWrapperConstants.ACTION_APPROVALUNDO);
        assertNotNull(CommandWrapperConstants.ACTION_DISBURSE);
        assertNotNull(CommandWrapperConstants.ACTION_DISBURSALUNDO);
        assertNotNull(CommandWrapperConstants.ACTION_DISCOUNTFEE);
        assertNotNull(CommandWrapperConstants.ACTION_ACTIVATE);
        assertNotNull(CommandWrapperConstants.ACTION_CLOSE);
        assertNotNull(CommandWrapperConstants.ACTION_WITHDRAW);
        assertNotNull(CommandWrapperConstants.ACTION_REACTIVATE);
        assertNotNull(CommandWrapperConstants.ACTION_PROPOSETRANSFER);
        assertNotNull(CommandWrapperConstants.ACTION_PROPOSEANDACCEPTTRANSFER);
    }
}