package org.apache.fineract.portfolio.workingcapitalloannearbreach.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalNearBreachTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalNearBreach obj = new WorkingCapitalNearBreach();
        assertNotNull(obj);
    }
}