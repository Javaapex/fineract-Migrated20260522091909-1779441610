package org.apache.fineract.portfolio.workingcapitalloanbreach.validator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalBreachParseAndValidatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(WorkingCapitalBreachParseAndValidator.class);
        assertNotNull(WorkingCapitalBreachParseAndValidator.BREACH_FREQUENCY_PARAM);
        assertNotNull(WorkingCapitalBreachParseAndValidator.BREACH_FREQUENCY_TYPE_PARAM);
        assertNotNull(WorkingCapitalBreachParseAndValidator.BREACH_AMOUNT_CALCULATION_TYPE_PARAM);
        assertNotNull(WorkingCapitalBreachParseAndValidator.BREACH_AMOUNT_PARAM);
        assertNotNull(WorkingCapitalBreachParseAndValidator.NAME_PARAM);
    }
}