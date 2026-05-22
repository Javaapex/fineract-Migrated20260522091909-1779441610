package org.apache.fineract.portfolio.collectionsheet.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IndividualCollectionSheetLoanFlatDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        IndividualCollectionSheetLoanFlatData obj = new IndividualCollectionSheetLoanFlatData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getClientName();
        obj.getClientId();
        obj.getLoanId();
        obj.getAccountId();
        obj.getAccountStatusId();
        obj.getProductShortName();
        obj.getProductId();
        obj.getCurrency();
        obj.getDisbursementAmount();
        obj.getPrincipalDue();
    }
}