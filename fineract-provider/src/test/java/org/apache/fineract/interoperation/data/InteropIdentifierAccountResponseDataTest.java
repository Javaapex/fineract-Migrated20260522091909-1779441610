package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropIdentifierAccountResponseDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropIdentifierAccountResponseData obj = new InteropIdentifierAccountResponseData(1L, 1L, 1L, new java.util.HashMap<>(), null, null);
        assertNotNull(obj);
        obj.getAccountId();
    }
}