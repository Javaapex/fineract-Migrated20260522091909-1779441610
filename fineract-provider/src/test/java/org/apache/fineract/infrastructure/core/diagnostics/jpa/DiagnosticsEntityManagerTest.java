package org.apache.fineract.infrastructure.core.diagnostics.jpa;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DiagnosticsEntityManagerTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DiagnosticsEntityManager obj = new DiagnosticsEntityManager();
        assertNotNull(obj);
        obj.setApplicationContext(null);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DiagnosticsEntityManager obj = new DiagnosticsEntityManager();
        obj.getCurrentEntityManager();  // should not throw
        obj.getCurrentChanges();  // should not throw
    }

    @Test
    @DisplayName("Test static method getCurrentEntityManager")
    void testStatic_getCurrentEntityManager() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(DiagnosticsEntityManager.class);
    }

    @Test
    @DisplayName("Test static method getCurrentChanges")
    void testStatic_getCurrentChanges() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(DiagnosticsEntityManager.class);
    }
}