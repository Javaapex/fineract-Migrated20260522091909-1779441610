package org.apache.fineract.infrastructure.core.diagnostics.jpa;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StatementLoggingCustomizerConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StatementLoggingCustomizerCondition obj = new StatementLoggingCustomizerCondition();
        assertNotNull(obj);
    }
}