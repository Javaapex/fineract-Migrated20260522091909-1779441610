package org.apache.fineract.portfolio.fund.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FundsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FundsApiResource obj = new FundsApiResource();
        assertNotNull(obj);
    }
}