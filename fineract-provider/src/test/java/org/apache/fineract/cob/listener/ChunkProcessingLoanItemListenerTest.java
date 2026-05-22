package org.apache.fineract.cob.listener;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChunkProcessingLoanItemListenerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ChunkProcessingLoanItemListener obj = new ChunkProcessingLoanItemListener(null, null);
        assertNotNull(obj);
    }
}