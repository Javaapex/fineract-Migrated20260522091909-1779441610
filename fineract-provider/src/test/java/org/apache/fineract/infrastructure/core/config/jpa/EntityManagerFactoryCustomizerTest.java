package org.apache.fineract.infrastructure.core.config.jpa;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EntityManagerFactoryCustomizerTest {

    @Test
    @DisplayName("Test interface exists")
    void testInterfaceExists() throws Exception {
        assertNotNull(EntityManagerFactoryCustomizer.class);
    }
}