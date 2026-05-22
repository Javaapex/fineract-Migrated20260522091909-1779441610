package org.apache.fineract.infrastructure.event.external.service.serialization.serializer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessEventSerializerTest {

    @Test
    @DisplayName("Test interface exists")
    void testInterfaceExists() throws Exception {
        assertNotNull(BusinessEventSerializer.class);
    }
}