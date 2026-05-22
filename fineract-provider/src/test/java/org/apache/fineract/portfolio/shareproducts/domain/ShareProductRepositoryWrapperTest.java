package org.apache.fineract.portfolio.shareproducts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareProductRepositoryWrapper obj = new ShareProductRepositoryWrapper(null);
        assertNotNull(obj);
    }
}