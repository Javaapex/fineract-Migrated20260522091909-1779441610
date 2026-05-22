package org.apache.fineract.investor.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalTransferOwnerDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalTransferOwnerData obj = new ExternalTransferOwnerData();
        assertNotNull(obj);
    }
}