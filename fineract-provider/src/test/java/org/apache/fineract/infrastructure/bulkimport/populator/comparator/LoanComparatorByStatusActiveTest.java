package org.apache.fineract.infrastructure.bulkimport.populator.comparator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanComparatorByStatusActiveTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanComparatorByStatusActive obj = new LoanComparatorByStatusActive();
        assertNotNull(obj);
    }
}