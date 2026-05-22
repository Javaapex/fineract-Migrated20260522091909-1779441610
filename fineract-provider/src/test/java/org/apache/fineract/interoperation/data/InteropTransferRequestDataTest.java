package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropTransferRequestDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropTransferRequestData obj = new InteropTransferRequestData(null, null, null, null, null, "test", null, new java.util.ArrayList<>(), null, null, null);
        assertNotNull(obj);
        obj.getTransferCode();
        obj.getFspFee();
        obj.getFspCommission();
    }
}