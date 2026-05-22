package org.apache.fineract.portfolio.transfer.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransferApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(TransferApiConstants.class);
        assertNotNull(TransferApiConstants.localeParamName);
        assertNotNull(TransferApiConstants.dateFormatParamName);
        assertNotNull(TransferApiConstants.idParamName);
        assertNotNull(TransferApiConstants.destinationGroupIdParamName);
        assertNotNull(TransferApiConstants.clients);
        assertNotNull(TransferApiConstants.inheritDestinationGroupLoanOfficer);
        assertNotNull(TransferApiConstants.newStaffIdParamName);
        assertNotNull(TransferApiConstants.transferActiveLoans);
        assertNotNull(TransferApiConstants.destinationOfficeIdParamName);
        assertNotNull(TransferApiConstants.note);
        assertNotNull(TransferApiConstants.transferDate);
        assertNotNull(TransferApiConstants.transferClientLoanException);
        assertNotNull(TransferApiConstants.transferClientLoanExceptionMessage);
        assertNotNull(TransferApiConstants.transferClientSavingsException);
        assertNotNull(TransferApiConstants.transferClientSavingsExceptionMessage);
        assertNotNull(TransferApiConstants.transferClientToSameOfficeException);
        assertNotNull(TransferApiConstants.transferClientToSameOfficeExceptionMessage);
    }
}