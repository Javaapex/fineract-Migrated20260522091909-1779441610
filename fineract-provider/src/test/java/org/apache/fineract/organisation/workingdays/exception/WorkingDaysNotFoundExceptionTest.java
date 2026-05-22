package org.apache.fineract.organisation.workingdays.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingDaysNotFoundExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingDaysNotFoundException obj = new WorkingDaysNotFoundException();
        assertNotNull(obj);
    }
}