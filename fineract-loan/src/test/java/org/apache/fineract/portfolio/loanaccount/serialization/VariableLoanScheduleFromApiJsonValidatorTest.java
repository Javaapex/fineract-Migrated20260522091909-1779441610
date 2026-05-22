package org.apache.fineract.portfolio.loanaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class VariableLoanScheduleFromApiJsonValidatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(VariableLoanScheduleFromApiJsonValidator.class);
        assertNotNull(VariableLoanScheduleFromApiJsonValidator.VARIABLE_SCHEDULESUPPORTED_PARAMETERS);
        assertNotNull(VariableLoanScheduleFromApiJsonValidator.VARIABLE_SCHEDULESUPPORTED_ARRAY_PARAMETERS);
        assertNotNull(VariableLoanScheduleFromApiJsonValidator.VARIABLE_SCHEDULE_MODIFIED_PARAMETERS);
        assertNotNull(VariableLoanScheduleFromApiJsonValidator.VARIABLE_SCHEDULE_NEW_INSTALLMENT_PARAMETERS);
        assertNotNull(VariableLoanScheduleFromApiJsonValidator.VARIABLE_SCHEDULE_DELETE_INSTALLMENT_PARAMETERS);
        assertNotNull(VariableLoanScheduleFromApiJsonValidator.LOAN);
    }
}