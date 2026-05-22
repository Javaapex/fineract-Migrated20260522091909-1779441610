package org.apache.fineract.organisation.monetary.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApplicationCurrencyRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ApplicationCurrencyRepositoryWrapper obj = new ApplicationCurrencyRepositoryWrapper(null);
        assertNotNull(obj);
    }
}