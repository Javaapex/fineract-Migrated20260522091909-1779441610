package org.apache.fineract.portfolio.paymentdetail.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentDetailWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentDetailWritePlatformServiceJpaRepositoryImpl obj = new PaymentDetailWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}