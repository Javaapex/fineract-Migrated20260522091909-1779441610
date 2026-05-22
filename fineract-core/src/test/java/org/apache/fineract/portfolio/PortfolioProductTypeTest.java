package org.apache.fineract.portfolio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PortfolioProductTypeTest {

    @Test
    @DisplayName("Test PortfolioProductType enum values")
    void testValues() throws Exception {
        PortfolioProductType[] vals = PortfolioProductType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (PortfolioProductType v : vals) {
            assertEquals(v, PortfolioProductType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (PortfolioProductType v : PortfolioProductType.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (PortfolioProductType v : PortfolioProductType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isSavingProduct")
    void test_isSavingProduct() throws Exception {
        for (PortfolioProductType v : PortfolioProductType.values()) {
            assertNotNull(v.isSavingProduct());
        }
    }

    @Test
    @DisplayName("Test isLoanProduct")
    void test_isLoanProduct() throws Exception {
        for (PortfolioProductType v : PortfolioProductType.values()) {
            assertNotNull(v.isLoanProduct());
        }
    }

    @Test
    @DisplayName("Test isClient")
    void test_isClient() throws Exception {
        for (PortfolioProductType v : PortfolioProductType.values()) {
            assertNotNull(v.isClient());
        }
    }
}