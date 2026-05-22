package org.apache.fineract.client.feign;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractMultipartEncoderTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FineractMultipartEncoder obj = new FineractMultipartEncoder(null);
        assertNotNull(obj);
        obj.getName();
        obj.getFileName();
        obj.getFileData();
        obj.getContentType();
        obj.getTextValue();
    }
}