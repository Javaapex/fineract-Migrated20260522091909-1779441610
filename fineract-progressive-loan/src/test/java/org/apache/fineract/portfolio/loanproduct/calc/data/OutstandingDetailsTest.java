package org.apache.fineract.portfolio.loanproduct.calc.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OutstandingDetailsTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OutstandingDetails obj = new OutstandingDetails();
        assertNotNull(obj);
    }
}