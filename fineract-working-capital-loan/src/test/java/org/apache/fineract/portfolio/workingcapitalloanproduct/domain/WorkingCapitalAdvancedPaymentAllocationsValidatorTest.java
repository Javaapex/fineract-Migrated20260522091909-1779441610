package org.apache.fineract.portfolio.workingcapitalloanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalAdvancedPaymentAllocationsValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalAdvancedPaymentAllocationsValidator obj = new WorkingCapitalAdvancedPaymentAllocationsValidator();
        assertNotNull(obj);
    }
}