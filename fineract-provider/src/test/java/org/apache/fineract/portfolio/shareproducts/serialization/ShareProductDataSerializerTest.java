package org.apache.fineract.portfolio.shareproducts.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductDataSerializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareProductDataSerializer obj = new ShareProductDataSerializer(null, null, null);
        assertNotNull(obj);
    }
}