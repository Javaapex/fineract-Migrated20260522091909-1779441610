package org.apache.fineract.portfolio.savings.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsOfficerAssignmentExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsOfficerAssignmentException obj = new SavingsOfficerAssignmentException(null, null);
        assertNotNull(obj);
    }
}