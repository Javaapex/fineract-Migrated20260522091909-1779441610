package org.apache.fineract.portfolio.account.data.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountTransSearchParamTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountTransSearchParam obj = new AccountTransSearchParam();
        assertNotNull(obj);
    }
}