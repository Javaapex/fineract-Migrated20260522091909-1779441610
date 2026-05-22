package org.apache.fineract.organisation.workingdays.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateWorkingDaysCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateWorkingDaysCommandHandler obj = new UpdateWorkingDaysCommandHandler();
        assertNotNull(obj);
    }
}