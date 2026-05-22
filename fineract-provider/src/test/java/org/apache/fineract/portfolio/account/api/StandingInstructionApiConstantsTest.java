package org.apache.fineract.portfolio.account.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(StandingInstructionApiConstants.class);
        assertNotNull(StandingInstructionApiConstants.STANDING_INSTRUCTION_RESOURCE_NAME);
        assertNotNull(StandingInstructionApiConstants.nameParamName);
        assertNotNull(StandingInstructionApiConstants.priorityParamName);
        assertNotNull(StandingInstructionApiConstants.instructionTypeParamName);
        assertNotNull(StandingInstructionApiConstants.statusParamName);
        assertNotNull(StandingInstructionApiConstants.amountParamName);
        assertNotNull(StandingInstructionApiConstants.validFromParamName);
        assertNotNull(StandingInstructionApiConstants.validTillParamName);
        assertNotNull(StandingInstructionApiConstants.recurrenceTypeParamName);
        assertNotNull(StandingInstructionApiConstants.recurrenceFrequencyParamName);
        assertNotNull(StandingInstructionApiConstants.recurrenceIntervalParamName);
        assertNotNull(StandingInstructionApiConstants.recurrenceOnMonthDayParamName);
        assertNotNull(StandingInstructionApiConstants.monthDayFormatParamName);
    }
}