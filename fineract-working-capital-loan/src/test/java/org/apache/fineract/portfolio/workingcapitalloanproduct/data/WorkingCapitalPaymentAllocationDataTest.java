package org.apache.fineract.portfolio.workingcapitalloanproduct.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalPaymentAllocationDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalPaymentAllocationData obj = new WorkingCapitalPaymentAllocationData();
        assertNotNull(obj);
    }
}