package org.apache.fineract.infrastructure.creditbureau.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditReportWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreditReportWritePlatformServiceImpl obj = new CreditReportWritePlatformServiceImpl(null, null, null, null);
        assertNotNull(obj);
        obj.getCreditReport();
    }
}