package org.apache.fineract.portfolio.shareaccounts.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountTransactionDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ShareAccountTransactionData obj = new ShareAccountTransactionData();
        assertNotNull(obj);
    }
}