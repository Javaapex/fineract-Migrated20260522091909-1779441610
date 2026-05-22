package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UnlockProcessedLoansTaskletTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UnlockProcessedLoansTasklet obj = new UnlockProcessedLoansTasklet(null);
        assertNotNull(obj);
    }
}