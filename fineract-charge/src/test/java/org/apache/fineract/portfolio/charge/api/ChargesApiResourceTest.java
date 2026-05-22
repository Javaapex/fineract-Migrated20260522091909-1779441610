package org.apache.fineract.portfolio.charge.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargesApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ChargesApiResource obj = new ChargesApiResource();
        assertNotNull(obj);
    }
}