package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InlineCOBLoanItemProcessorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InlineCOBLoanItemProcessor obj = new InlineCOBLoanItemProcessor(null, null);
        assertNotNull(obj);
    }
}