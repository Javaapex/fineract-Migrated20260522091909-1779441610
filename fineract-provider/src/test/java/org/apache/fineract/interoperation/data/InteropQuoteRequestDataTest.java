package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropQuoteRequestDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropQuoteRequestData obj = new InteropQuoteRequestData(null, "test", null, null, null, null, "test", null, null, new java.util.ArrayList<>(), null, null, null);
        assertNotNull(obj);
        obj.getQuoteCode();
        obj.getAmountType();
        obj.getFees();
    }
}