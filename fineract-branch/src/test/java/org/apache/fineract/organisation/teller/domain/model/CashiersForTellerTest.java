package org.apache.fineract.organisation.teller.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CashiersForTellerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CashiersForTeller obj = new CashiersForTeller();
        assertNotNull(obj);
    }
}