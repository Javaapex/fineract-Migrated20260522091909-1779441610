package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropRefundDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InteropRefundData obj = new InteropRefundData();
        assertNotNull(obj);
    }
}