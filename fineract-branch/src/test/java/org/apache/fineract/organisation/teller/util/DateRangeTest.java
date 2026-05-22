package org.apache.fineract.organisation.teller.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DateRangeTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(DateRange.class);
        assertNotNull(DateRange.LOG);
        assertNotNull(DateRange.ISO_8601_DATE_PATTERN);
        assertNotNull(DateRange.RANGE_DELIMITER);
    }
}