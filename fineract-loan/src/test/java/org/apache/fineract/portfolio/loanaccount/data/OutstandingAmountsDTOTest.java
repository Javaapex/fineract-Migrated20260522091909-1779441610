package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OutstandingAmountsDTOTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        OutstandingAmountsDTO obj = new OutstandingAmountsDTO(null);
        assertNotNull(obj);
        obj.getTotalOutstanding();
    }
}