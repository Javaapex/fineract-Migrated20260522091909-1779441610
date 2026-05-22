package org.apache.fineract.accounting.journalentry.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxPaymentDTOTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TaxPaymentDTO obj = new TaxPaymentDTO();
        assertNotNull(obj);
    }
}