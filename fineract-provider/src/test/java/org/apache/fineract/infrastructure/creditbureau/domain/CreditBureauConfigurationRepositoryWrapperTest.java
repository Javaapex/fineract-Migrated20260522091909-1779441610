package org.apache.fineract.infrastructure.creditbureau.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauConfigurationRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreditBureauConfigurationRepositoryWrapper obj = new CreditBureauConfigurationRepositoryWrapper(null);
        assertNotNull(obj);
        obj.getCreditBureauConfigData();
    }
}