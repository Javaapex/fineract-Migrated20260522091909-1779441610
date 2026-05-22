package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanItemProcessorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanItemProcessor obj = new LoanItemProcessor(null, null);
        assertNotNull(obj);
    }
}