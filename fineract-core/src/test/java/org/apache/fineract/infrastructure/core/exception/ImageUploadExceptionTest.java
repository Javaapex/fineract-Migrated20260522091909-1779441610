package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ImageUploadExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ImageUploadException obj = new ImageUploadException("test");
        assertNotNull(obj);
    }
}