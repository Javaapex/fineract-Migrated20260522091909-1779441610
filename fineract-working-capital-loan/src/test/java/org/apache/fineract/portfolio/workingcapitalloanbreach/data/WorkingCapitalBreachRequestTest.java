package org.apache.fineract.portfolio.workingcapitalloanbreach.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalBreachRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalBreachRequest obj = new WorkingCapitalBreachRequest();
        assertNotNull(obj);
    }
}