package org.apache.fineract.portfolio.loanaccount.loanschedule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PrincipalInterestTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PrincipalInterest obj = new PrincipalInterest(null, null, null);
        assertNotNull(obj);
        obj.getRescheduleInterestPortion();
    }
}