package org.apache.fineract.portfolio.shareproducts.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductDividendPayOutDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareProductDividendPayOutData obj = new ShareProductDividendPayOutData(null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}