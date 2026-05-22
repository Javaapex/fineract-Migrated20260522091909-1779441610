package org.apache.fineract.commands.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuditSearchDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AuditSearchData obj = new AuditSearchData();
        assertNotNull(obj);
    }
}