package org.apache.fineract.infrastructure.core.service.migration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SchemaUpgradeNeededExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SchemaUpgradeNeededException obj = new SchemaUpgradeNeededException("test");
        assertNotNull(obj);
    }
}