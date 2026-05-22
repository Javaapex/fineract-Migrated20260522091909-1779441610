package org.apache.fineract.infrastructure.creditbureau.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditReportNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreditReportNotFoundException obj = new CreditReportNotFoundException(null);
        assertNotNull(obj);
    }
}