package org.apache.fineract.portfolio.workingcapitalloannearbreach.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalNearBreachRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalNearBreachRequest obj = new WorkingCapitalNearBreachRequest();
        assertNotNull(obj);
    }
}