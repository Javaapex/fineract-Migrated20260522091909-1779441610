package org.apache.fineract.cob.listener;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalChunkProcessingLoanItemListenerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalChunkProcessingLoanItemListener obj = new WorkingCapitalChunkProcessingLoanItemListener(null, null);
        assertNotNull(obj);
    }
}