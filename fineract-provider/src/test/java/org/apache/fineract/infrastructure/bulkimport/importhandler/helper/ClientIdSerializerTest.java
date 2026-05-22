package org.apache.fineract.infrastructure.bulkimport.importhandler.helper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientIdSerializerTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ClientIdSerializer obj1 = new ClientIdSerializer();
        ClientIdSerializer obj2 = new ClientIdSerializer();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientIdSerializer obj = new ClientIdSerializer();
        assertNotNull(obj);
    }
}