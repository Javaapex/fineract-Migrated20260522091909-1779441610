package org.apache.fineract.infrastructure.core.auditing;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JpaAuditingHandlerRegistrarTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JpaAuditingHandlerRegistrar obj = new JpaAuditingHandlerRegistrar();
        assertNotNull(obj);
    }
}