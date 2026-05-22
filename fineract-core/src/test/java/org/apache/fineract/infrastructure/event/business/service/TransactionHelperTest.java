package org.apache.fineract.infrastructure.event.business.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransactionHelperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TransactionHelper obj = new TransactionHelper();
        assertNotNull(obj);
    }
}