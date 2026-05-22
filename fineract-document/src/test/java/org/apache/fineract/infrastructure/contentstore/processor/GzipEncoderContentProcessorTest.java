package org.apache.fineract.infrastructure.contentstore.processor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GzipEncoderContentProcessorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GzipEncoderContentProcessor obj = new GzipEncoderContentProcessor();
        assertNotNull(obj);
    }
}