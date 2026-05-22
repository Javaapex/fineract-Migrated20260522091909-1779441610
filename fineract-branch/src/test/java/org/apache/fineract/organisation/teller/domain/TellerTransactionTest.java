package org.apache.fineract.organisation.teller.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TellerTransactionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TellerTransaction obj = new TellerTransaction();
        assertNotNull(obj);
    }
}