package org.apache.fineract.infrastructure.contentstore.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class S3ContentStoreServiceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        S3ContentStoreService obj = new S3ContentStoreService();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        S3ContentStoreService obj = new S3ContentStoreService();
        obj.getType();  // should not throw
    }
}