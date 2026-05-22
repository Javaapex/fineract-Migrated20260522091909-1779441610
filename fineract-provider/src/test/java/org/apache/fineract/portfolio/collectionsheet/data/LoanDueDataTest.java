package org.apache.fineract.portfolio.collectionsheet.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanDueDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanDueData obj = new LoanDueData(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getLoanId();
        obj.getAccountId();
        obj.getAccountStatusId();
        obj.getProductShortName();
        obj.getProductId();
        obj.getCurrency();
        obj.getDisbursementAmount();
        obj.getPrincipalDue();
        obj.getPrincipalPaid();
        obj.getInterestDue();
    }
}