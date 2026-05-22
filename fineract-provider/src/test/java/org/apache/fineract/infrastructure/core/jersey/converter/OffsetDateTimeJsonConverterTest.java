package org.apache.fineract.infrastructure.core.jersey.converter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OffsetDateTimeJsonConverterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OffsetDateTimeJsonConverter obj = new OffsetDateTimeJsonConverter();
        assertNotNull(obj);
    }
}