package org.apache.fineract.portfolio.account.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountConfiguration obj = new AccountConfiguration();
        assertNotNull(obj);
    }
}