package org.apache.fineract.portfolio.account.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountTransfersDetailDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountTransfersDetailDataValidator obj = new AccountTransfersDetailDataValidator(null);
        assertNotNull(obj);
    }
}