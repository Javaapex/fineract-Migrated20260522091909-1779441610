package org.apache.fineract.infrastructure.documentmanagement.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ImageApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ImageApiConstants.class);
        assertNotNull(ImageApiConstants.IMAGE_API_PARAM_MAX_WIDTH);
        assertNotNull(ImageApiConstants.IMAGE_API_PARAM_MAX_HEIGHT);
        assertNotNull(ImageApiConstants.IMAGE_API_PARAM_OUTPUT);
        assertNotNull(ImageApiConstants.IMAGE_API_VALUE_OUTPUT_INLINE_OCTET);
        assertNotNull(ImageApiConstants.IMAGE_API_VALUE_IMAGE_TYPE_JPG);
        assertNotNull(ImageApiConstants.IMAGE_API_VALUE_ENCODING_BASE64);
        assertNotNull(ImageApiConstants.IMAGE_API_VALUE_IMAGE_TYPE_GIF);
        assertNotNull(ImageApiConstants.IMAGE_API_VALUE_IMAGE_TYPE_PNG);
    }
}