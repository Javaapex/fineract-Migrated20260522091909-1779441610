package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.client;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientBusinessEventSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientBusinessEventSerializer obj = new ClientBusinessEventSerializer();
        assertNotNull(obj);
    }
}