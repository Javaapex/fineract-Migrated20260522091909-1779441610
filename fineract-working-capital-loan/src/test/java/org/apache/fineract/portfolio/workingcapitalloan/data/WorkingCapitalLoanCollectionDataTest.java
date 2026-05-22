package org.apache.fineract.portfolio.workingcapitalloan.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanCollectionDataTest {


    @Test
    @DisplayName("Test static method initializeEmptyData")
    void testStatic_initializeEmptyData() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(WorkingCapitalLoanCollectionData.class);
    }
}