package org.apache.fineract.infrastructure.bulkimport.importhandler.helper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTransactionEnumValueSerialiserTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsAccountTransactionEnumValueSerialiser obj = new SavingsAccountTransactionEnumValueSerialiser();
        assertNotNull(obj);
    }
}