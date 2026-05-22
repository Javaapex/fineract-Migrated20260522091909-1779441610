package org.apache.fineract.portfolio.workingcapitalloannearbreach.validator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalNearBreachParseAndValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalNearBreachParseAndValidator obj = new WorkingCapitalNearBreachParseAndValidator();
        assertNotNull(obj);
    }
}