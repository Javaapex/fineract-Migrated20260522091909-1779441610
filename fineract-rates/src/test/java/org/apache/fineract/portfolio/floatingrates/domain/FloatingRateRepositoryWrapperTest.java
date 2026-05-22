package org.apache.fineract.portfolio.floatingrates.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FloatingRateRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FloatingRateRepositoryWrapper obj = new FloatingRateRepositoryWrapper(null);
        assertNotNull(obj);
    }
}