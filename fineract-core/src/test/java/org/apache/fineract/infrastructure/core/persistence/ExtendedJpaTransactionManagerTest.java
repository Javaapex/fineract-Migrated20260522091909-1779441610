package org.apache.fineract.infrastructure.core.persistence;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExtendedJpaTransactionManagerTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExtendedJpaTransactionManager obj = new ExtendedJpaTransactionManager();
        assertNotNull(obj);
        obj.setLifecycleCallbacks(new java.util.ArrayList<>());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ExtendedJpaTransactionManager obj = new ExtendedJpaTransactionManager();
        obj.isReadOnlyConnection();  // should not throw
    }
}