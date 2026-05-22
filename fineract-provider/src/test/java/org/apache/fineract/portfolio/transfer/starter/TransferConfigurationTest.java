package org.apache.fineract.portfolio.transfer.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransferConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TransferConfiguration obj = new TransferConfiguration();
        assertNotNull(obj);
    }
}