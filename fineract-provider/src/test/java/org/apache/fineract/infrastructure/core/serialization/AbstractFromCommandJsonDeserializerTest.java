package org.apache.fineract.infrastructure.core.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AbstractFromCommandJsonDeserializerTest {

    @Test
    @DisplayName("Test abstract class exists")
    void testClassExists() throws Exception {
        assertNotNull(AbstractFromCommandJsonDeserializer.class);
    }
}
