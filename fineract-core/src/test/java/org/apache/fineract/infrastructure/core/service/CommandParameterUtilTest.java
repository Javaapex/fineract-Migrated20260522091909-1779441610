package org.apache.fineract.infrastructure.core.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandParameterUtilTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(CommandParameterUtil.class);
        assertNotNull(CommandParameterUtil.GENERATE_COLLECTION_SHEET_COMMAND_VALUE);
        assertNotNull(CommandParameterUtil.SAVE_COLLECTION_SHEET_COMMAND_VALUE);
        assertNotNull(CommandParameterUtil.INTERMEDIARY_SALE_COMMAND_VALUE);
        assertNotNull(CommandParameterUtil.SALE_COMMAND_VALUE);
        assertNotNull(CommandParameterUtil.BUY_BACK_COMMAND_VALUE);
        assertNotNull(CommandParameterUtil.CANCEL_COMMAND_VALUE);
        assertNotNull(CommandParameterUtil.UPDATE_COMMAND_VALUE);
        assertNotNull(CommandParameterUtil.DELETE_COMMAND_VALUE);
        assertNotNull(CommandParameterUtil.CREATE_COMMAND_VALUE);
    }
}