package org.apache.fineract.infrastructure.contentstore.processor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GzipDecoderContentProcessorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GzipDecoderContentProcessor obj = new GzipDecoderContentProcessor();
        assertNotNull(obj);
    }
}