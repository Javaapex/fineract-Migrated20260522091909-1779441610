package org.apache.fineract.portfolio.shareaccounts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareAccountRepositoryWrapper obj = new ShareAccountRepositoryWrapper(null);
        assertNotNull(obj);
    }
}