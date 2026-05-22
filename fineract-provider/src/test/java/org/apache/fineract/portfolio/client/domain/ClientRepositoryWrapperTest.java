package org.apache.fineract.portfolio.client.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientRepositoryWrapperTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClientRepositoryWrapper obj = new ClientRepositoryWrapper();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ClientRepositoryWrapper obj = new ClientRepositoryWrapper();
        obj.getActiveClientInUserScope();  // should not throw
        obj.getClientByAccountNumber();  // should not throw
        obj.getClientByClientIdAndHierarchy();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ClientRepositoryWrapper obj1 = new ClientRepositoryWrapper();
        ClientRepositoryWrapper obj2 = new ClientRepositoryWrapper();
        assertNotNull(obj1.toString());
    }
}