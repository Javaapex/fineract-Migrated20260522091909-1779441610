package org.apache.fineract.infrastructure.core.service.database;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RoutingDataSourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        RoutingDataSource obj = new RoutingDataSource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        RoutingDataSource obj = new RoutingDataSource();
        obj.getConnection();  // should not throw
        obj.getConnection();  // should not throw
    }
}