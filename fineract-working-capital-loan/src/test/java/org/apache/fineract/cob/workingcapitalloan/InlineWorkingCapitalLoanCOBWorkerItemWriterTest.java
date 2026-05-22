package org.apache.fineract.cob.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InlineWorkingCapitalLoanCOBWorkerItemWriterTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InlineWorkingCapitalLoanCOBWorkerItemWriter obj = new InlineWorkingCapitalLoanCOBWorkerItemWriter(null, null, null);
        assertNotNull(obj);
    }
}