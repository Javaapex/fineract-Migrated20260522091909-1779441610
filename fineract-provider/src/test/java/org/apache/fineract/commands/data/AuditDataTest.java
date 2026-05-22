package org.apache.fineract.commands.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuditDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AuditData obj = new AuditData();
        assertNotNull(obj);
    }
}