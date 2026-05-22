package org.apache.fineract.portfolio.tax.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxComponentRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TaxComponentRepositoryWrapper obj = new TaxComponentRepositoryWrapper(null);
        assertNotNull(obj);
    }
}