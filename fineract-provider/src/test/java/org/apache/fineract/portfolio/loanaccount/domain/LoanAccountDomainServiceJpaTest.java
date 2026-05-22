package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAccountDomainServiceJpaTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanAccountDomainServiceJpa obj = new LoanAccountDomainServiceJpa();
        assertNotNull(obj);
        obj.setLoanDelinquencyTag(null);
        obj.setLoanDelinquencyTag(null);
    }
}