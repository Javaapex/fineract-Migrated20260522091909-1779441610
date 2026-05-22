package org.apache.fineract.portfolio.loanaccount.rescheduleloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RescheduleLoansApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(RescheduleLoansApiConstants.class);
        assertNotNull(RescheduleLoansApiConstants.ENTITY_NAME);
        assertNotNull(RescheduleLoansApiConstants.LOAN_RESCHEDULE_REASON);
        assertNotNull(RescheduleLoansApiConstants.localeParamName);
        assertNotNull(RescheduleLoansApiConstants.dateFormatParamName);
        assertNotNull(RescheduleLoansApiConstants.loanIdParamName);
        assertNotNull(RescheduleLoansApiConstants.graceOnPrincipalParamName);
        assertNotNull(RescheduleLoansApiConstants.recurringMoratoriumOnPrincipalPeriodsParamName);
        assertNotNull(RescheduleLoansApiConstants.graceOnInterestParamName);
        assertNotNull(RescheduleLoansApiConstants.extraTermsParamName);
        assertNotNull(RescheduleLoansApiConstants.rescheduleFromDateParamName);
        assertNotNull(RescheduleLoansApiConstants.recalculateInterestParamName);
        assertNotNull(RescheduleLoansApiConstants.newInterestRateParamName);
        assertNotNull(RescheduleLoansApiConstants.rescheduleReasonIdParamName);
        assertNotNull(RescheduleLoansApiConstants.rescheduleReasonCommentParamName);
        assertNotNull(RescheduleLoansApiConstants.submittedOnDateParamName);
        assertNotNull(RescheduleLoansApiConstants.adjustedDueDateParamName);
        assertNotNull(RescheduleLoansApiConstants.rescheduleForMultiDisbursementNotSupportedErrorCode);
        assertNotNull(RescheduleLoansApiConstants.rescheduleMultipleOperationsNotSupportedErrorCode);
        assertNotNull(RescheduleLoansApiConstants.rescheduleSelectedOperationNotSupportedErrorCode);
        assertNotNull(RescheduleLoansApiConstants.rescheduleNotAllowedFromInterestRateZeroErrorCode);
    }
}