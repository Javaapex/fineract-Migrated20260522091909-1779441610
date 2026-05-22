package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalInlineCOBLoanItemReaderTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalInlineCOBLoanItemReader obj = new WorkingCapitalInlineCOBLoanItemReader(null);
        assertNotNull(obj);
    }
}