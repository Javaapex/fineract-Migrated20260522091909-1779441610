package org.apache.fineract.portfolio.workingcapitalloan.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProjectedAmortizationScheduleNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProjectedAmortizationScheduleNotFoundException obj = new ProjectedAmortizationScheduleNotFoundException(null);
        assertNotNull(obj);
    }
}