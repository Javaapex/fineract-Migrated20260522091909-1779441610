package org.apache.fineract.organisation.workingdays.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingDayValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingDayValidator obj = new WorkingDayValidator(null);
        assertNotNull(obj);
    }
}