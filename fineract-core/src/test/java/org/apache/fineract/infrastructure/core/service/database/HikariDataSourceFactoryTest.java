package org.apache.fineract.infrastructure.core.service.database;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HikariDataSourceFactoryTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HikariDataSourceFactory obj = new HikariDataSourceFactory();
        assertNotNull(obj);
    }
}