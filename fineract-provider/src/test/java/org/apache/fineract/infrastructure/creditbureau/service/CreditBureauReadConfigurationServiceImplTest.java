package org.apache.fineract.infrastructure.creditbureau.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauReadConfigurationServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreditBureauReadConfigurationServiceImpl obj = new CreditBureauReadConfigurationServiceImpl(null, null);
        assertNotNull(obj);
    }
}