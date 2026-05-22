package org.apache.fineract.infrastructure.core.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandProcessingResultTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CommandProcessingResult obj = new CommandProcessingResult(null, null, null, null, null, 1L);
        assertNotNull(obj);
        obj.getChanges();
        obj.hasChanges();
        obj.isRollbackTransaction();
    }
}