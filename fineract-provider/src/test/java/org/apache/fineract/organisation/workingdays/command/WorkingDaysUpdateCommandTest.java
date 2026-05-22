package org.apache.fineract.organisation.workingdays.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingDaysUpdateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingDaysUpdateCommand obj = new WorkingDaysUpdateCommand();
        assertNotNull(obj);
    }
}