package org.apache.fineract.infrastructure.core.service.migration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatabaseAwareMigrationContextProviderTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DatabaseAwareMigrationContextProvider obj = new DatabaseAwareMigrationContextProvider(null);
        assertNotNull(obj);
    }
}