package org.apache.fineract.portfolio.collectionsheet;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollectionSheetConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(CollectionSheetConstants.class);
        assertNotNull(CollectionSheetConstants.COLLECTIONSHEET_RESOURCE_NAME);
        assertNotNull(CollectionSheetConstants.localeParamName);
        assertNotNull(CollectionSheetConstants.dateFormatParamName);
        assertNotNull(CollectionSheetConstants.transactionDateParamName);
        assertNotNull(CollectionSheetConstants.actualDisbursementDateParamName);
        assertNotNull(CollectionSheetConstants.bulkRepaymentTransactionsParamName);
        assertNotNull(CollectionSheetConstants.bulkDisbursementTransactionsParamName);
        assertNotNull(CollectionSheetConstants.bulkSavingsDueTransactionsParamName);
        assertNotNull(CollectionSheetConstants.noteParamName);
        assertNotNull(CollectionSheetConstants.calendarIdParamName);
        assertNotNull(CollectionSheetConstants.officeIdParamName);
        assertNotNull(CollectionSheetConstants.staffIdParamName);
        assertNotNull(CollectionSheetConstants.isTransactionDateOnNonMeetingDateParamName);
        assertNotNull(CollectionSheetConstants.clientsAttendanceParamName);
        assertNotNull(CollectionSheetConstants.clientIdParamName);
        assertNotNull(CollectionSheetConstants.attendanceTypeParamName);
        assertNotNull(CollectionSheetConstants.loanIdParamName);
        assertNotNull(CollectionSheetConstants.savingsIdParamName);
        assertNotNull(CollectionSheetConstants.transactionAmountParamName);
        assertNotNull(CollectionSheetConstants.depositAccountTypeParamName);
    }
}