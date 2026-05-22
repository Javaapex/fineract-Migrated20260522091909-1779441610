package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropTransactionsDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropTransactionsData obj = new InteropTransactionsData(1L, new java.util.ArrayList<>());
        assertNotNull(obj);
    }
}