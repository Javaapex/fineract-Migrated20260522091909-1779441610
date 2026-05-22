package org.apache.fineract.mix.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixTaxonomyDataTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(MixTaxonomyData.class);
        assertNotNull(MixTaxonomyData.PORTFOLIO);
        assertNotNull(MixTaxonomyData.BALANCE_SHEET);
        assertNotNull(MixTaxonomyData.INCOME);
        assertNotNull(MixTaxonomyData.EXPENSE);
        assertNotNull(MixTaxonomyData.serialVersionUID);
    }
}