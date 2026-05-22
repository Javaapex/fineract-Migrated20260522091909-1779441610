package org.apache.fineract.infrastructure.event.external.service.serialization.serializer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessEventSerializerFactoryTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BusinessEventSerializerFactory obj = new BusinessEventSerializerFactory();
        assertNotNull(obj);
    }
}