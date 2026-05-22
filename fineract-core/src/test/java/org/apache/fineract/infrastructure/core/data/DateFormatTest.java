package org.apache.fineract.infrastructure.core.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DateFormatTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(DateFormat.class);
        assertNotNull(DateFormat.INVALID_DATE_FORMAT_MESSAGE);
        assertNotNull(DateFormat.VALIDATION_ERROR_MESSAGE);
        assertNotNull(DateFormat.DATE_FORMAT_NULL_MESSAGE);
        assertNotNull(DateFormat.INVALID_DATE_FORMAT_PREFIX);
        assertNotNull(DateFormat.TIME_PATTERN);
        assertNotNull(DateFormat.YEAR_PATTERN_OLD);
        assertNotNull(DateFormat.YEAR_PATTERN_NEW);
        assertNotNull(DateFormat.dateFormat);
    }
}