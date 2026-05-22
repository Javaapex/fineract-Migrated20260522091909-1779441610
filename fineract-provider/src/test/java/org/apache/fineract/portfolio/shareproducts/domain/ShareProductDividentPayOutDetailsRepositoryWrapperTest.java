package org.apache.fineract.portfolio.shareproducts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductDividentPayOutDetailsRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareProductDividentPayOutDetailsRepositoryWrapper obj = new ShareProductDividentPayOutDetailsRepositoryWrapper(null);
        assertNotNull(obj);
    }
}