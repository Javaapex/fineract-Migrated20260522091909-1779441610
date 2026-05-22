package org.apache.fineract.organisation.workingdays.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingDaysApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(WorkingDaysApiConstants.class);
        assertNotNull(WorkingDaysApiConstants.WORKING_DAYS_RESOURCE_NAME);
        assertNotNull(WorkingDaysApiConstants.recurrence);
        assertNotNull(WorkingDaysApiConstants.repayment_rescheduling_enum);
        assertNotNull(WorkingDaysApiConstants.idParamName);
        assertNotNull(WorkingDaysApiConstants.rescheduleRepaymentTemplate);
        assertNotNull(WorkingDaysApiConstants.localeParamName);
        assertNotNull(WorkingDaysApiConstants.extendTermForDailyRepayments);
        assertNotNull(WorkingDaysApiConstants.extendTermForRepaymentsOnHolidays);
    }
}