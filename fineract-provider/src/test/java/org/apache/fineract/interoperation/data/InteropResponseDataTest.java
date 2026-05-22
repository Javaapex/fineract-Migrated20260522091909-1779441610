package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropResponseDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropResponseData obj = new InteropResponseData(1L, 1L, 1L, new java.util.HashMap<>(), null, null, null, null, new java.util.ArrayList<>());
        assertNotNull(obj);
        obj.getTransactionCode();
        obj.getState();
        obj.getExpiration();
        obj.getExpirationDate();
        obj.getExtensionList();
    }
}