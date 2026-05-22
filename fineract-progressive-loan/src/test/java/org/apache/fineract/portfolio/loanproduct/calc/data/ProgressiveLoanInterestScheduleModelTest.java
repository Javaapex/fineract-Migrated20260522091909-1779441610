package org.apache.fineract.portfolio.loanproduct.calc.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProgressiveLoanInterestScheduleModelTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProgressiveLoanInterestScheduleModel obj = new ProgressiveLoanInterestScheduleModel(null, null, null, null);
        assertNotNull(obj);
        obj.hasOverdueCorrectionsBeyondDate();
        obj.hasOverdueCorrectionsOnDate();
        obj.getInterestRate();
        obj.getRelatedRepaymentPeriods();
        obj.getLoanTermInDays();
        obj.getStartDate();
        obj.getMaturityDate();
        obj.getTotalDueInterest();
        obj.getTotalDuePrincipal();
        obj.getTotalPaidInterest();
    }
}