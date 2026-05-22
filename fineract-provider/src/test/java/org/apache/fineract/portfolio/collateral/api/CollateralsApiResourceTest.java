package org.apache.fineract.portfolio.collateral.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralsApiResource obj = new CollateralsApiResource();
        assertNotNull(obj);
    }
}