package org.apache.fineract.portfolio.shareproducts.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductDividendAssemblerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ShareProductDividendAssembler obj = new ShareProductDividendAssembler();
        assertNotNull(obj);
    }
}