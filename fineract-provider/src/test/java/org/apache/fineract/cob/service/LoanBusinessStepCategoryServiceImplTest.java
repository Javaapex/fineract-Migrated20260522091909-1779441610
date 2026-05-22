package org.apache.fineract.cob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanBusinessStepCategoryServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanBusinessStepCategoryServiceImpl obj = new LoanBusinessStepCategoryServiceImpl();
        assertNotNull(obj);
    }
}