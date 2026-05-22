package org.apache.fineract.portfolio.loanaccount.rescheduleloan.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRescheduleRequestStatusEnumDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanRescheduleRequestStatusEnumData obj = new LoanRescheduleRequestStatusEnumData(1L, "test", "test");
        assertNotNull(obj);
        obj.isPendingApproval();
        obj.isApproved();
        obj.isRejected();
    }
}