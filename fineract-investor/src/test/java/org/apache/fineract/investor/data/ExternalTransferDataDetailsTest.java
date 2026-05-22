package org.apache.fineract.investor.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalTransferDataDetailsTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalTransferDataDetails obj = new ExternalTransferDataDetails();
        assertNotNull(obj);
    }
}