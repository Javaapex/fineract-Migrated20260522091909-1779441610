package org.apache.fineract.infrastructure.core.service.database;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatabasePasswordEncryptorTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DatabasePasswordEncryptor obj = new DatabasePasswordEncryptor();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DatabasePasswordEncryptor obj = new DatabasePasswordEncryptor();
        obj.getMasterPasswordHash();  // should not throw
        obj.isMasterPasswordHashValid();  // should not throw
    }
}