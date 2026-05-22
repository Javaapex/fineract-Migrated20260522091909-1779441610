package org.apache.fineract.infrastructure.core.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandProcessingResultJsonSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CommandProcessingResultJsonSerializer obj = new CommandProcessingResultJsonSerializer();
        assertNotNull(obj);
    }
}