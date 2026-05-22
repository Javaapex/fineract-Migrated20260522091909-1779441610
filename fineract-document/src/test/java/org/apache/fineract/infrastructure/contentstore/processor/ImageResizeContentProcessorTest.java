package org.apache.fineract.infrastructure.contentstore.processor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ImageResizeContentProcessorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ImageResizeContentProcessor.class);
        assertNotNull(ImageResizeContentProcessor.IMAGE_RESIZE_PREFIX);
        assertNotNull(ImageResizeContentProcessor.IMAGE_RESIZE_PARAM_MAX_WIDTH);
        assertNotNull(ImageResizeContentProcessor.IMAGE_RESIZE_PARAM_MAX_HEIGHT);
        assertNotNull(ImageResizeContentProcessor.IMAGE_RESIZE_PARAM_FORMAT);
        assertNotNull(ImageResizeContentProcessor.VALID_IMAGE_FORMATS);
    }
}