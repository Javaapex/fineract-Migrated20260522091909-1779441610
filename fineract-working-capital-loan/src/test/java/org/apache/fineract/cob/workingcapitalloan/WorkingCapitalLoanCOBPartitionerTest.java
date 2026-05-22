package org.apache.fineract.cob.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanCOBPartitionerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanCOBPartitioner obj = new WorkingCapitalLoanCOBPartitioner(null, null, 1L, null, null, null);
        assertNotNull(obj);
    }
}