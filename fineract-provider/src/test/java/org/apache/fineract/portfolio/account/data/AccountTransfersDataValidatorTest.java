package org.apache.fineract.portfolio.account.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountTransfersDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountTransfersDataValidator obj = new AccountTransfersDataValidator(null, null);
        assertNotNull(obj);
    }
}