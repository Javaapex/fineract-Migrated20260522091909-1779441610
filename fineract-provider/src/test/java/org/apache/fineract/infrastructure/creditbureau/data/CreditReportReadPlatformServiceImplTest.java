package org.apache.fineract.infrastructure.creditbureau.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditReportReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreditReportReadPlatformServiceImpl obj = new CreditReportReadPlatformServiceImpl(null, null);
        assertNotNull(obj);
    }
}