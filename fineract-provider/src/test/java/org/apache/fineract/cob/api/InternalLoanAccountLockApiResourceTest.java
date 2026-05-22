package org.apache.fineract.cob.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InternalLoanAccountLockApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InternalLoanAccountLockApiResource obj = new InternalLoanAccountLockApiResource();
        assertNotNull(obj);
    }
}