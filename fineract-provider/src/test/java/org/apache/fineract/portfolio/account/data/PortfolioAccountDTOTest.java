package org.apache.fineract.portfolio.account.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PortfolioAccountDTOTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PortfolioAccountDTO obj = new PortfolioAccountDTO(null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getAccountTypeId();
        obj.getClientId();
        obj.getCurrencyCode();
        obj.getAccountStatus();
        obj.getFirstAccountStatus();
        obj.getDepositType();
        obj.isExcludeOverDraftAccounts();
        obj.getGroupId();
    }
}