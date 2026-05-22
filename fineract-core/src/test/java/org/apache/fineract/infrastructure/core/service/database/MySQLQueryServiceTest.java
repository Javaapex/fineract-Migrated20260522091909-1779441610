package org.apache.fineract.infrastructure.core.service.database;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MySQLQueryServiceTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MySQLQueryService obj = new MySQLQueryService(null);
        assertNotNull(obj);
        obj.isSupported();
        obj.isTablePresent();
        obj.getTableColumns();
        obj.getTableIndexes();
    }
}