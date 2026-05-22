package org.apache.fineract.interoperation.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropUtilTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(InteropUtil.class);
        assertNotNull(InteropUtil.ISO8601_DATE_TIME_FORMAT);
        assertNotNull(InteropUtil.ISO8601_DATE_FORMAT);
        assertNotNull(InteropUtil.DEFAULT_LOCALE);
        assertNotNull(InteropUtil.ROOT_PATH);
        assertNotNull(InteropUtil.DEFAULT_ROUTING_CODE);
        assertNotNull(InteropUtil.ENTITY_NAME_IDENTIFIER);
        assertNotNull(InteropUtil.ENTITY_NAME_REQUEST);
        assertNotNull(InteropUtil.ENTITY_NAME_QUOTE);
        assertNotNull(InteropUtil.ENTITY_NAME_TRANSFER);
        assertNotNull(InteropUtil.ACTION_TRANSFER_PREPARE);
        assertNotNull(InteropUtil.ACTION_TRANSFER_COMMIT);
        assertNotNull(InteropUtil.ACTION_TRANSFER_RELEASE);
        assertNotNull(InteropUtil.PARAM_LOCALE);
        assertNotNull(InteropUtil.PARAM_DATE_FORMAT);
        assertNotNull(InteropUtil.PARAM_TRANSACTION_CODE);
        assertNotNull(InteropUtil.PARAM_REQUEST_CODE);
        assertNotNull(InteropUtil.PARAM_QUOTE_CODE);
        assertNotNull(InteropUtil.PARAM_TRANSFER_CODE);
        assertNotNull(InteropUtil.PARAM_ACCOUNT_ID);
        assertNotNull(InteropUtil.PARAM_AMOUNT_TYPE);
    }
}