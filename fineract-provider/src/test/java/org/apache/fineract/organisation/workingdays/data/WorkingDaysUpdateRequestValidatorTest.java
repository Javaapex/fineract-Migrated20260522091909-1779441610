package org.apache.fineract.organisation.workingdays.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingDaysUpdateRequestValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingDaysUpdateRequestValidator obj = new WorkingDaysUpdateRequestValidator();
        assertNotNull(obj);
    }
}