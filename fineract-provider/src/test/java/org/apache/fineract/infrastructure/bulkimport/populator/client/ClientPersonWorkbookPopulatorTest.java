package org.apache.fineract.infrastructure.bulkimport.populator.client;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientPersonWorkbookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientPersonWorkbookPopulator obj = new ClientPersonWorkbookPopulator(null, null, new java.util.ArrayList<>(), new java.util.ArrayList<>(), new java.util.ArrayList<>(), new java.util.ArrayList<>(), new java.util.ArrayList<>(), new java.util.ArrayList<>());
        assertNotNull(obj);
    }
}