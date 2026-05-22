package org.apache.fineract.portfolio.savings.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsOfficerUnassignmentExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsOfficerUnassignmentException obj = new SavingsOfficerUnassignmentException(null);
        assertNotNull(obj);
    }
}