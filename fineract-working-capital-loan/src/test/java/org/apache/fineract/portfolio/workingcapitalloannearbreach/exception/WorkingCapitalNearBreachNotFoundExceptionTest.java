package org.apache.fineract.portfolio.workingcapitalloannearbreach.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalNearBreachNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalNearBreachNotFoundException obj = new WorkingCapitalNearBreachNotFoundException(null);
        assertNotNull(obj);
    }
}