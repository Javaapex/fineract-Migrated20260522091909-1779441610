package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropRequestDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropRequestData obj = new InteropRequestData(null, "test", null, null, null, null, "test", null, null, new java.util.ArrayList<>());
        assertNotNull(obj);
        obj.getTransactionCode();
        obj.getRequestCode();
        obj.getAccountId();
        obj.getAmount();
        obj.getTransactionType();
        obj.getTransactionRole();
        obj.getNote();
        obj.getGeoCode();
        obj.getExpiration();
        obj.getExpirationLocalDate();
    }
}