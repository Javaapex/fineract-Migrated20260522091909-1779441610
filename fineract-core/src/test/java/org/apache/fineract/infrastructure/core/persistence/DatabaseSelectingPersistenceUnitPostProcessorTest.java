package org.apache.fineract.infrastructure.core.persistence;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatabaseSelectingPersistenceUnitPostProcessorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DatabaseSelectingPersistenceUnitPostProcessor obj = new DatabaseSelectingPersistenceUnitPostProcessor(null);
        assertNotNull(obj);
    }
}