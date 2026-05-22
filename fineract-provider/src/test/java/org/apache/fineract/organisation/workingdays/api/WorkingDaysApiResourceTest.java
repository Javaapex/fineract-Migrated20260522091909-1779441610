package org.apache.fineract.organisation.workingdays.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingDaysApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingDaysApiResource obj = new WorkingDaysApiResource();
        assertNotNull(obj);
    }
}