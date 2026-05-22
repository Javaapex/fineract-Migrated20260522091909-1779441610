package org.apache.fineract.portfolio.charge.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ChargeRequest obj = new ChargeRequest();
        assertNotNull(obj);
    }
}