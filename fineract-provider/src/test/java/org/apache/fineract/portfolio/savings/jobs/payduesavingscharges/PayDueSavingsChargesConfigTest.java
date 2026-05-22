package org.apache.fineract.portfolio.savings.jobs.payduesavingscharges;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PayDueSavingsChargesConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PayDueSavingsChargesConfig obj = new PayDueSavingsChargesConfig();
        assertNotNull(obj);
    }
}