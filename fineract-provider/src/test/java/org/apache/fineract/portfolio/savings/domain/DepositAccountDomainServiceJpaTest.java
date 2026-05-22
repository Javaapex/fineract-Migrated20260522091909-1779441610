package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountDomainServiceJpaTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DepositAccountDomainServiceJpa obj = new DepositAccountDomainServiceJpa();
        assertNotNull(obj);
    }
}