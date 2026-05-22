package org.apache.fineract.portfolio.delinquency.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyWritePlatformServiceHelperTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DelinquencyWritePlatformServiceHelper obj = new DelinquencyWritePlatformServiceHelper();
        assertNotNull(obj);
        obj.setLoanDelinquencyTag("test");
    }
}