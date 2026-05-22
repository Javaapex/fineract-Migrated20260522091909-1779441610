package org.apache.fineract.cob.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InlineWorkingCapitalLoanCOBWorkerItemListenerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InlineWorkingCapitalLoanCOBWorkerItemListener obj = new InlineWorkingCapitalLoanCOBWorkerItemListener(null, null);
        assertNotNull(obj);
    }
}