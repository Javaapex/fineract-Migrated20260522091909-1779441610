package org.apache.fineract.portfolio.account.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountAssociationsDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountAssociationsData obj = new AccountAssociationsData(null, null, null);
        assertNotNull(obj);
    }
}