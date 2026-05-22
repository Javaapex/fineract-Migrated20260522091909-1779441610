package org.apache.fineract.portfolio.account;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PortfolioAccountTypeTest {

    @Test
    @DisplayName("Test PortfolioAccountType enum values")
    void testValues() throws Exception {
        PortfolioAccountType[] vals = PortfolioAccountType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (PortfolioAccountType v : vals) {
            assertEquals(v, PortfolioAccountType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (PortfolioAccountType v : PortfolioAccountType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (PortfolioAccountType v : PortfolioAccountType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (PortfolioAccountType v : PortfolioAccountType.values()) {
            assertNotNull(v.fromInt());
        }
    }
}