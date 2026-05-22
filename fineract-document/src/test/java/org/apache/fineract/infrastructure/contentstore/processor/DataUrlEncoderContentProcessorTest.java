package org.apache.fineract.infrastructure.contentstore.processor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DataUrlEncoderContentProcessorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DataUrlEncoderContentProcessor obj = new DataUrlEncoderContentProcessor();
        assertNotNull(obj);
    }
}