package org.apache.fineract.portfolio.shareproducts.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ShareProductWritePlatformServiceJpaRepositoryImpl obj = new ShareProductWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}