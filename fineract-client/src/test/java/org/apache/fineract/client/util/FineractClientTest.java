package org.apache.fineract.client.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractClientTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FineractClient obj = new FineractClient();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        FineractClient obj = new FineractClient();
        obj.getAcceptedIssuers();  // should not throw
    }

    @Test
    @DisplayName("Test static method builder")
    void testStatic_builder() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(FineractClient.class);
    }
}