package org.apache.fineract.portfolio.charge.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ChargeRepositoryWrapper obj = new ChargeRepositoryWrapper(null);
        assertNotNull(obj);
    }
}