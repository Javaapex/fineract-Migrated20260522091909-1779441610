package org.apache.fineract.infrastructure.contentstore.processor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class Base64DecoderContentProcessorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        Base64DecoderContentProcessor obj = new Base64DecoderContentProcessor();
        assertNotNull(obj);
    }
}