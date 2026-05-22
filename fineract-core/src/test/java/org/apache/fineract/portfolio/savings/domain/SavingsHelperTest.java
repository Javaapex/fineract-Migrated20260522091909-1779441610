package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsHelperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsHelper obj = new SavingsHelper(null);
        assertNotNull(obj);
    }
}