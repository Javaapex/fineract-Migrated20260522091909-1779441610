package org.apache.fineract.commands.jobs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PurgeProcessedCommandsConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PurgeProcessedCommandsConfig obj = new PurgeProcessedCommandsConfig();
        assertNotNull(obj);
    }
}