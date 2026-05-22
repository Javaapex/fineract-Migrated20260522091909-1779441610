package org.apache.fineract.portfolio.shareaccounts.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountSchedularServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ShareAccountSchedularServiceImpl obj = new ShareAccountSchedularServiceImpl();
        assertNotNull(obj);
    }
}