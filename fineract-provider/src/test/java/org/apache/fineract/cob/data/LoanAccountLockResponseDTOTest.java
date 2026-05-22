package org.apache.fineract.cob.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAccountLockResponseDTOTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanAccountLockResponseDTO obj = new LoanAccountLockResponseDTO();
        assertNotNull(obj);
    }
}