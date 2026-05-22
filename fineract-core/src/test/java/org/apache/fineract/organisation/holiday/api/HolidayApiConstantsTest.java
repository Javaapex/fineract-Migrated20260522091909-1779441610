package org.apache.fineract.organisation.holiday.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HolidayApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(HolidayApiConstants.class);
        assertNotNull(HolidayApiConstants.HOLIDAY_RESOURCE_NAME);
        assertNotNull(HolidayApiConstants.localeParamName);
        assertNotNull(HolidayApiConstants.dateFormatParamName);
        assertNotNull(HolidayApiConstants.idParamName);
        assertNotNull(HolidayApiConstants.nameParamName);
        assertNotNull(HolidayApiConstants.fromDateParamName);
        assertNotNull(HolidayApiConstants.toDateParamName);
        assertNotNull(HolidayApiConstants.descriptionParamName);
        assertNotNull(HolidayApiConstants.officesParamName);
        assertNotNull(HolidayApiConstants.officeIdParamName);
        assertNotNull(HolidayApiConstants.repaymentsRescheduledToParamName);
        assertNotNull(HolidayApiConstants.processed);
        assertNotNull(HolidayApiConstants.status);
        assertNotNull(HolidayApiConstants.reschedulingType);
    }
}