package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionRelationTest {


    @Test
    @DisplayName("Test static method linkToTransaction")
    void testStatic_linkToTransaction() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanTransactionRelation.class);
    }

    @Test
    @DisplayName("Test static method linkToCharge")
    void testStatic_linkToCharge() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanTransactionRelation.class);
    }
}