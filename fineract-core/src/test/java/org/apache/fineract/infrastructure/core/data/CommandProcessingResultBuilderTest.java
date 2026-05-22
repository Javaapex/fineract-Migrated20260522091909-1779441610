package org.apache.fineract.infrastructure.core.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandProcessingResultBuilderTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CommandProcessingResultBuilder obj = new CommandProcessingResultBuilder();
        assertNotNull(obj);
        obj.setRollbackTransaction(true);
    }
}