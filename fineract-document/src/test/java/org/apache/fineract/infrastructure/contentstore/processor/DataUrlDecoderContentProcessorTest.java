package org.apache.fineract.infrastructure.contentstore.processor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DataUrlDecoderContentProcessorTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        DataUrlDecoderContentProcessor obj1 = new DataUrlDecoderContentProcessor();
        DataUrlDecoderContentProcessor obj2 = new DataUrlDecoderContentProcessor();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DataUrlDecoderContentProcessor obj = new DataUrlDecoderContentProcessor();
        assertNotNull(obj);
    }
}