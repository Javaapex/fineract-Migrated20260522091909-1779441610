package org.apache.fineract.investor.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalTransferResponseDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalTransferResponseData obj = new ExternalTransferResponseData();
        assertNotNull(obj);
    }
}