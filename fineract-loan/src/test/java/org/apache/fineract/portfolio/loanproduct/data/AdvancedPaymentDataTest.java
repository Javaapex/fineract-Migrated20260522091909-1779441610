package org.apache.fineract.portfolio.loanproduct.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdvancedPaymentDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AdvancedPaymentData obj = new AdvancedPaymentData();
        assertNotNull(obj);
    }
}