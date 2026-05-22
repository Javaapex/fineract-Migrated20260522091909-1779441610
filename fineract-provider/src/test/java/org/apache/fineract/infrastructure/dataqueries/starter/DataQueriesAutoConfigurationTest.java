package org.apache.fineract.infrastructure.dataqueries.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DataQueriesAutoConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DataQueriesAutoConfiguration obj = new DataQueriesAutoConfiguration();
        assertNotNull(obj);
    }
}