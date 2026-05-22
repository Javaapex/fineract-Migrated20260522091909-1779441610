package org.apache.fineract.infrastructure.core.service.migration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantReadOnlyPasswordEncryptionTaskTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TenantReadOnlyPasswordEncryptionTask obj = new TenantReadOnlyPasswordEncryptionTask();
        assertNotNull(obj);
        obj.setUp("test");
        obj.setFileOpener(null);
        obj.setApplicationContext(null);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TenantReadOnlyPasswordEncryptionTask obj = new TenantReadOnlyPasswordEncryptionTask();
        obj.getConfirmationMessage();  // should not throw
    }
}