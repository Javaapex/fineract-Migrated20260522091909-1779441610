package org.apache.fineract.infrastructure.event.external.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalConfigurationsUpdateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalConfigurationsUpdateCommand obj = new ExternalConfigurationsUpdateCommand();
        assertNotNull(obj);
    }
}