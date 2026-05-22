package org.apache.fineract.portfolio.loanaccount.guarantor.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorDomainServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GuarantorDomainServiceImpl obj = new GuarantorDomainServiceImpl();
        assertNotNull(obj);
    }
}