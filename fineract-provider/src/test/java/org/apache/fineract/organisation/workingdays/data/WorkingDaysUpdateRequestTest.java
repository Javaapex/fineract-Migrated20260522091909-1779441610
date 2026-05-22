package org.apache.fineract.organisation.workingdays.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingDaysUpdateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingDaysUpdateRequest obj = new WorkingDaysUpdateRequest();
        assertNotNull(obj);
    }
}