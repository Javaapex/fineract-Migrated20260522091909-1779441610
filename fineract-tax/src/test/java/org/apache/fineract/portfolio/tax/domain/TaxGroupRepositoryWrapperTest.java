package org.apache.fineract.portfolio.tax.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxGroupRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TaxGroupRepositoryWrapper obj = new TaxGroupRepositoryWrapper(null);
        assertNotNull(obj);
    }
}