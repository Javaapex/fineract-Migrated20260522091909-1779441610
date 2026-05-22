package org.apache.fineract.infrastructure.reportmailingjob.validation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportMailingJobValidator obj = new ReportMailingJobValidator(null);
        assertNotNull(obj);
        obj.isValidEmail();
    }
}