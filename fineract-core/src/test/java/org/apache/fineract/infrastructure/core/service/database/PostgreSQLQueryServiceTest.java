package org.apache.fineract.infrastructure.core.service.database;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PostgreSQLQueryServiceTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PostgreSQLQueryService obj = new PostgreSQLQueryService(null);
        assertNotNull(obj);
        obj.isSupported();
        obj.isTablePresent();
        obj.getTableColumns();
        obj.getTableIndexes();
    }
}