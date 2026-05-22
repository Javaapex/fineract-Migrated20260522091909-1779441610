package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountDomainServiceJpaTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountDomainServiceJpa obj = new SavingsAccountDomainServiceJpa(null, null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}