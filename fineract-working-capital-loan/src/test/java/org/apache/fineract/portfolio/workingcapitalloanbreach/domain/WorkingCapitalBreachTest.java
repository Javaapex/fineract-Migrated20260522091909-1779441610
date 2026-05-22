package org.apache.fineract.portfolio.workingcapitalloanbreach.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalBreachTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalBreach obj = new WorkingCapitalBreach();
        assertNotNull(obj);
    }
}