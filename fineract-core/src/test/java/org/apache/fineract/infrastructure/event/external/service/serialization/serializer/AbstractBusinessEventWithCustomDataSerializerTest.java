package org.apache.fineract.infrastructure.event.external.service.serialization.serializer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AbstractBusinessEventWithCustomDataSerializerTest {

    @Test
    @DisplayName("Test abstract class exists")
    void testClassExists() throws Exception {
        assertNotNull(AbstractBusinessEventWithCustomDataSerializer.class);
    }
}
