package org.apache.fineract.portfolio.workingcapitalloan.calc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProjectedPaymentTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProjectedPayment obj = new ProjectedPayment();
        assertNotNull(obj);
    }
}