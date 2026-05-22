package org.apache.fineract.cob.listener;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InlineCOBLoanItemListenerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InlineCOBLoanItemListener obj = new InlineCOBLoanItemListener(null, null);
        assertNotNull(obj);
    }
}