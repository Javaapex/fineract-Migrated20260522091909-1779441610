package org.apache.fineract.portfolio.loanaccount.guarantor.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorWritePlatformServiceJpaRepositoryIImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GuarantorWritePlatformServiceJpaRepositoryIImpl obj = new GuarantorWritePlatformServiceJpaRepositoryIImpl(null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}