package org.apache.fineract.infrastructure.core.boot;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractWebApplicationConfigurationTest {

    @Test
    @DisplayName("Test abstract class exists")
    void testClassExists() throws Exception {
        assertNotNull(FineractWebApplicationConfiguration.class);
    }
}
