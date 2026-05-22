package org.apache.fineract.adhocquery.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdhocQueryConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AdhocQueryConfiguration obj = new AdhocQueryConfiguration();
        assertNotNull(obj);
    }
}