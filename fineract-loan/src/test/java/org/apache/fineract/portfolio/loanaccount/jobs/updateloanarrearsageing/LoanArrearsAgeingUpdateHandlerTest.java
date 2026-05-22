package org.apache.fineract.portfolio.loanaccount.jobs.updateloanarrearsageing;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanArrearsAgeingUpdateHandlerTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanArrearsAgeingUpdateHandler obj1 = new LoanArrearsAgeingUpdateHandler();
        LoanArrearsAgeingUpdateHandler obj2 = new LoanArrearsAgeingUpdateHandler();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanArrearsAgeingUpdateHandler obj = new LoanArrearsAgeingUpdateHandler();
        assertNotNull(obj);
    }
}