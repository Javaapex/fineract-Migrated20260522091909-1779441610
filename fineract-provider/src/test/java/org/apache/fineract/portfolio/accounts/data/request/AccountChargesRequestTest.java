package org.apache.fineract.portfolio.accounts.data.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountChargesRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountChargesRequest obj = new AccountChargesRequest();
        assertNotNull(obj);
    }
}