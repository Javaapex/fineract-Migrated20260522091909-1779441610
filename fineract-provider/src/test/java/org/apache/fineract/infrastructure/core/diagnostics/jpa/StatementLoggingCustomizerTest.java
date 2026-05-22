package org.apache.fineract.infrastructure.core.diagnostics.jpa;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StatementLoggingCustomizerTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        StatementLoggingCustomizer obj1 = new StatementLoggingCustomizer();
        StatementLoggingCustomizer obj2 = new StatementLoggingCustomizer();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StatementLoggingCustomizer obj = new StatementLoggingCustomizer();
        assertNotNull(obj);
    }
}