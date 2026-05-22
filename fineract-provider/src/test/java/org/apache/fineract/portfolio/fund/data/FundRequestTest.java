package org.apache.fineract.portfolio.fund.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FundRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FundRequest obj = new FundRequest();
        assertNotNull(obj);
    }
}