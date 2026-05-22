package org.apache.fineract.cob.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanCOBWorkerItemWriterTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanCOBWorkerItemWriter obj = new WorkingCapitalLoanCOBWorkerItemWriter(null, null, null);
        assertNotNull(obj);
    }
}