package org.apache.fineract.cob.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UnlockProcessedWorkingCapitalLoansTaskletTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UnlockProcessedWorkingCapitalLoansTasklet obj = new UnlockProcessedWorkingCapitalLoansTasklet(null);
        assertNotNull(obj);
    }
}