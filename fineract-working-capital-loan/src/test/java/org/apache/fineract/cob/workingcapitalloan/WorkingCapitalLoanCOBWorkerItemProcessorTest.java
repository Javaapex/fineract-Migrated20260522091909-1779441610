package org.apache.fineract.cob.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanCOBWorkerItemProcessorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanCOBWorkerItemProcessor obj = new WorkingCapitalLoanCOBWorkerItemProcessor(null);
        assertNotNull(obj);
    }
}