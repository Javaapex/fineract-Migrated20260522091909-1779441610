package org.apache.fineract.portfolio.workingcapitalloanproduct.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalPaymentAllocationDataValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalPaymentAllocationDataValidator obj = new WorkingCapitalPaymentAllocationDataValidator();
        assertNotNull(obj);
    }
}