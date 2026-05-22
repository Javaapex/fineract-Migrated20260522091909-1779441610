package org.apache.fineract.portfolio.loanaccount.guarantor.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorsRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GuarantorsRequest obj = new GuarantorsRequest();
        assertNotNull(obj);
    }
}