package org.apache.fineract.portfolio.workingcapitalloanbreach.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalBreachNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalBreachNotFoundException obj = new WorkingCapitalBreachNotFoundException(null);
        assertNotNull(obj);
    }
}