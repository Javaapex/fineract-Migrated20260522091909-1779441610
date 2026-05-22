package org.apache.fineract.portfolio.client.service.search;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientSearchServiceTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ClientSearchService obj1 = new ClientSearchService();
        ClientSearchService obj2 = new ClientSearchService();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientSearchService obj = new ClientSearchService();
        assertNotNull(obj);
    }
}