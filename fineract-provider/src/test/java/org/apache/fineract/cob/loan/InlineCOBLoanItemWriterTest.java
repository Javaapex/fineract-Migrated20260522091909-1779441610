package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InlineCOBLoanItemWriterTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InlineCOBLoanItemWriter obj = new InlineCOBLoanItemWriter(null);
        assertNotNull(obj);
    }
}