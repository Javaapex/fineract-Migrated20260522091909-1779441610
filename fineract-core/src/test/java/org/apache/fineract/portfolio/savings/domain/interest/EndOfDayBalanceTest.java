package org.apache.fineract.portfolio.savings.domain.interest;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EndOfDayBalanceTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EndOfDayBalance obj = new EndOfDayBalance(null, null, null, null);
        assertNotNull(obj);
        obj.getNumberOfDays();
    }
}