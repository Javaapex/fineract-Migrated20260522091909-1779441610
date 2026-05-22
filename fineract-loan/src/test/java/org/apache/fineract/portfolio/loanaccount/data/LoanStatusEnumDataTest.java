package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanStatusEnumDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanStatusEnumData obj = new LoanStatusEnumData(null, null, null);
        assertNotNull(obj);
    }
}