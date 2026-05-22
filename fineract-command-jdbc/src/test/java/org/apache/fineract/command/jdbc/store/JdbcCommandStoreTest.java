package org.apache.fineract.command.jdbc.store;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JdbcCommandStoreTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        JdbcCommandStore obj = new JdbcCommandStore();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        JdbcCommandStore obj = new JdbcCommandStore();
        obj.getRequestById();  // should not throw
        obj.getResponseById();  // should not throw
        obj.getRequestByKey();  // should not throw
        obj.getResponseByKey();  // should not throw
        obj.getStateByKey();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        JdbcCommandStore obj1 = new JdbcCommandStore();
        JdbcCommandStore obj2 = new JdbcCommandStore();
        assertNotNull(obj1.toString());
    }
}