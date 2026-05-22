package org.apache.fineract.portfolio.shareproducts.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductCommandsServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ShareProductCommandsServiceImpl obj = new ShareProductCommandsServiceImpl();
        assertNotNull(obj);
    }
}