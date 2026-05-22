package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanItemWriterTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanItemWriter obj = new LoanItemWriter(null);
        assertNotNull(obj);
    }
}