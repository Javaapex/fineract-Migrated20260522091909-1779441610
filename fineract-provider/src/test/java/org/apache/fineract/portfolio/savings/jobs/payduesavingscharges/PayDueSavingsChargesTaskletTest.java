package org.apache.fineract.portfolio.savings.jobs.payduesavingscharges;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PayDueSavingsChargesTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PayDueSavingsChargesTasklet obj = new PayDueSavingsChargesTasklet();
        assertNotNull(obj);
    }
}