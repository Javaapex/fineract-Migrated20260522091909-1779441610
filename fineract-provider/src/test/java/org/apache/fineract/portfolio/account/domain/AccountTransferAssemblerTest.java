package org.apache.fineract.portfolio.account.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountTransferAssemblerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountTransferAssembler obj = new AccountTransferAssembler(null);
        assertNotNull(obj);
    }
}