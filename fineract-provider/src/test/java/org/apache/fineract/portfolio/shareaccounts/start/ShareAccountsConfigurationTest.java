package org.apache.fineract.portfolio.shareaccounts.start;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountsConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ShareAccountsConfiguration obj = new ShareAccountsConfiguration();
        assertNotNull(obj);
    }
}