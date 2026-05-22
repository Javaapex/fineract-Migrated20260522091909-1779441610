package org.apache.fineract.portfolio.savings.jobs.transferinteresttosavings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransferInterestToSavingsConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TransferInterestToSavingsConfig obj = new TransferInterestToSavingsConfig();
        assertNotNull(obj);
    }
}