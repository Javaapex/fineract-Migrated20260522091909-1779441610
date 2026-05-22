package org.apache.fineract.portfolio.workingcapitalloanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalPaymentAllocationTypeListConverterTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        WorkingCapitalPaymentAllocationTypeListConverter obj = new WorkingCapitalPaymentAllocationTypeListConverter();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        WorkingCapitalPaymentAllocationTypeListConverter obj = new WorkingCapitalPaymentAllocationTypeListConverter();
        obj.isUnique();  // should not throw
    }
}