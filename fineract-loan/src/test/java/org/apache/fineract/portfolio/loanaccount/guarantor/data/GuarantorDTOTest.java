package org.apache.fineract.portfolio.loanaccount.guarantor.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorDTOTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GuarantorDTO obj = new GuarantorDTO();
        assertNotNull(obj);
    }
}