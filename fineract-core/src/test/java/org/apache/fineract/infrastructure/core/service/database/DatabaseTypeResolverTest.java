package org.apache.fineract.infrastructure.core.service.database;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatabaseTypeResolverTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DatabaseTypeResolver obj = new DatabaseTypeResolver(null);
        assertNotNull(obj);
        obj.isPostgreSQL();
        obj.isMySQL();
    }
}