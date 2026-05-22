package org.apache.fineract.portfolio.client.adapter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientImageIdAdapterTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClientImageIdAdapter obj = new ClientImageIdAdapter();
        assertNotNull(obj);
        obj.set("test");
        assertEquals("test", obj.get());
    }
}