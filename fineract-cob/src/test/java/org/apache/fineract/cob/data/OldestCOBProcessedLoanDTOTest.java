package org.apache.fineract.cob.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OldestCOBProcessedLoanDTOTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OldestCOBProcessedLoanDTO obj = new OldestCOBProcessedLoanDTO();
        assertNotNull(obj);
    }
}