package org.apache.fineract.accounting.journalentry.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargePaymentDTOTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ChargePaymentDTO obj = new ChargePaymentDTO();
        assertNotNull(obj);
    }
}