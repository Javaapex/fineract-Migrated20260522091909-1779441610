package org.apache.fineract.infrastructure.sms.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SmsWritePlatformServiceJpaRepositoryImpl obj = new SmsWritePlatformServiceJpaRepositoryImpl(null, null, null);
        assertNotNull(obj);
    }
}