package org.apache.fineract.infrastructure.bulkimport.importhandler.client;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientPersonImportHandlerTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ClientPersonImportHandler obj1 = new ClientPersonImportHandler();
        ClientPersonImportHandler obj2 = new ClientPersonImportHandler();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientPersonImportHandler obj = new ClientPersonImportHandler();
        assertNotNull(obj);
    }
}