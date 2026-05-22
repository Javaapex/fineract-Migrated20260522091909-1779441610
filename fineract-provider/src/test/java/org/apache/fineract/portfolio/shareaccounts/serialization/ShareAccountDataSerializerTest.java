package org.apache.fineract.portfolio.shareaccounts.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountDataSerializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareAccountDataSerializer obj = new ShareAccountDataSerializer(null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}