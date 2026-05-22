package org.apache.fineract.infrastructure.dataqueries.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EntityTablesTest {

    @Test
    @DisplayName("Test EntityTables enum values")
    void testValues() throws Exception {
        EntityTables[] vals = EntityTables.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (EntityTables v : vals) {
            assertEquals(v, EntityTables.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getName")
    void test_getName() throws Exception {
        for (EntityTables v : EntityTables.values()) {
            assertNotNull(v.getName());
        }
    }

    @Test
    @DisplayName("Test getApptableName")
    void test_getApptableName() throws Exception {
        for (EntityTables v : EntityTables.values()) {
            assertNotNull(v.getApptableName());
        }
    }

    @Test
    @DisplayName("Test getForeignKeyColumnNameOnDatatable")
    void test_getForeignKeyColumnNameOnDatatable() throws Exception {
        for (EntityTables v : EntityTables.values()) {
            assertNotNull(v.getForeignKeyColumnNameOnDatatable());
        }
    }

    @Test
    @DisplayName("Test getRefColumn")
    void test_getRefColumn() throws Exception {
        for (EntityTables v : EntityTables.values()) {
            assertNotNull(v.getRefColumn());
        }
    }

    @Test
    @DisplayName("Test getCheckStatuses")
    void test_getCheckStatuses() throws Exception {
        for (EntityTables v : EntityTables.values()) {
            assertNotNull(v.getCheckStatuses());
        }
    }
}