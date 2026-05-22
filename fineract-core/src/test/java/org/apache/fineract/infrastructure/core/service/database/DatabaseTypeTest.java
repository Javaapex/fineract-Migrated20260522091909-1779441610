package org.apache.fineract.infrastructure.core.service.database;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatabaseTypeTest {

    @Test
    @DisplayName("Test DatabaseType enum values")
    void testValues() throws Exception {
        DatabaseType[] vals = DatabaseType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DatabaseType v : vals) {
            assertEquals(v, DatabaseType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test isMySql")
    void test_isMySql() throws Exception {
        for (DatabaseType v : DatabaseType.values()) {
            assertNotNull(v.isMySql());
        }
    }

    @Test
    @DisplayName("Test isPostgres")
    void test_isPostgres() throws Exception {
        for (DatabaseType v : DatabaseType.values()) {
            assertNotNull(v.isPostgres());
        }
    }
}