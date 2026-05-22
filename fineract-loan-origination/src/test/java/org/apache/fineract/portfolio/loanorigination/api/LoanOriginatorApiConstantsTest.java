package org.apache.fineract.portfolio.loanorigination.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(LoanOriginatorApiConstants.class);
        assertNotNull(LoanOriginatorApiConstants.RESOURCE_NAME);
        assertNotNull(LoanOriginatorApiConstants.RESOURCE_PATH);
        assertNotNull(LoanOriginatorApiConstants.ACTION_CREATE);
        assertNotNull(LoanOriginatorApiConstants.ACTION_UPDATE);
        assertNotNull(LoanOriginatorApiConstants.ACTION_DELETE);
        assertNotNull(LoanOriginatorApiConstants.ORIGINATOR_TYPE_CODE_NAME);
        assertNotNull(LoanOriginatorApiConstants.CHANNEL_TYPE_CODE_NAME);
        assertNotNull(LoanOriginatorApiConstants.EXTERNAL_ID_PARAM);
        assertNotNull(LoanOriginatorApiConstants.NAME_PARAM);
        assertNotNull(LoanOriginatorApiConstants.STATUS_PARAM);
        assertNotNull(LoanOriginatorApiConstants.ORIGINATOR_TYPE_ID_PARAM);
        assertNotNull(LoanOriginatorApiConstants.CHANNEL_TYPE_ID_PARAM);
        assertNotNull(LoanOriginatorApiConstants.CREATE_REQUEST_PARAMS);
        assertNotNull(LoanOriginatorApiConstants.UPDATE_REQUEST_PARAMS);
        assertNotNull(LoanOriginatorApiConstants.RESPONSE_PARAMS);
    }
}