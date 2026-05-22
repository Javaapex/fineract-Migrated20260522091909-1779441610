package org.apache.fineract.infrastructure.core.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class Base64EncodedImageTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        Base64EncodedImage obj = new Base64EncodedImage(null, null);
        assertNotNull(obj);
        obj.getBase64EncodedString();
        obj.getFileExtension();
    }
}