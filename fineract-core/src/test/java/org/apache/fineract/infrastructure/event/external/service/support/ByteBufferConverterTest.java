package org.apache.fineract.infrastructure.event.external.service.support;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ByteBufferConverterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ByteBufferConverter obj = new ByteBufferConverter();
        assertNotNull(obj);
    }
}