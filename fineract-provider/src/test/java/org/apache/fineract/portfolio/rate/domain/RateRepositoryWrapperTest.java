package org.apache.fineract.portfolio.rate.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RateRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RateRepositoryWrapper obj = new RateRepositoryWrapper(null);
        assertNotNull(obj);
    }
}