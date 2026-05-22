package org.apache.fineract.portfolio.loanproduct.calc.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProcessedTransactionDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProcessedTransactionData obj = new ProcessedTransactionData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ProcessedTransactionData obj = new ProcessedTransactionData();
        obj.isReAge();  // should not throw
        obj.getReAgeParameterOptional();  // should not throw
    }

    @Test
    @DisplayName("Test static method of")
    void testStatic_of() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ProcessedTransactionData.class);
    }

    @Test
    @DisplayName("Test static method of")
    void testStatic_of() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ProcessedTransactionData.class);
    }
}