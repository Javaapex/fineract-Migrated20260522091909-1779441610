package org.apache.fineract.cob.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAccountStayedLockedDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanAccountStayedLockedData obj = new LoanAccountStayedLockedData();
        assertNotNull(obj);
    }
}