package org.apache.fineract.portfolio.savings.jobs.transferinteresttosavings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransferInterestToSavingsTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TransferInterestToSavingsTasklet obj = new TransferInterestToSavingsTasklet();
        assertNotNull(obj);
    }
}