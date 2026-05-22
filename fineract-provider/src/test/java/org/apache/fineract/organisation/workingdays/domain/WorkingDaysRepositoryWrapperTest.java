package org.apache.fineract.organisation.workingdays.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingDaysRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingDaysRepositoryWrapper obj = new WorkingDaysRepositoryWrapper(null);
        assertNotNull(obj);
        obj.isWorkingDay();
    }
}