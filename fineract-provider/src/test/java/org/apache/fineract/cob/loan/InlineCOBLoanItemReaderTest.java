package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InlineCOBLoanItemReaderTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InlineCOBLoanItemReader obj = new InlineCOBLoanItemReader(null);
        assertNotNull(obj);
    }
}