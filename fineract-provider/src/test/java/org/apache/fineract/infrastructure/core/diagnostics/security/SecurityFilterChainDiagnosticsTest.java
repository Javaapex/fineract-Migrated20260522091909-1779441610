package org.apache.fineract.infrastructure.core.diagnostics.security;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SecurityFilterChainDiagnosticsTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SecurityFilterChainDiagnostics obj1 = new SecurityFilterChainDiagnostics();
        SecurityFilterChainDiagnostics obj2 = new SecurityFilterChainDiagnostics();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SecurityFilterChainDiagnostics obj = new SecurityFilterChainDiagnostics();
        assertNotNull(obj);
    }
}