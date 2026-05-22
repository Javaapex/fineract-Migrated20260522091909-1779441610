package org.apache.fineract.portfolio.savings.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsOfficerUnassignmentDateExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsOfficerUnassignmentDateException obj = new SavingsOfficerUnassignmentDateException(null, null, null);
        assertNotNull(obj);
    }
}