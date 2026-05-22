package org.apache.fineract.accounting.producttoaccountmapping.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdvancedMappingToExpenseAccountDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AdvancedMappingToExpenseAccountData obj = new AdvancedMappingToExpenseAccountData();
        assertNotNull(obj);
    }
}