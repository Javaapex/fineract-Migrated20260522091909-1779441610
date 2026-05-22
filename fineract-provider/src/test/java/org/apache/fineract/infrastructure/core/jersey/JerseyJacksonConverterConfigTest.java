package org.apache.fineract.infrastructure.core.jersey;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JerseyJacksonConverterConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JerseyJacksonConverterConfig obj = new JerseyJacksonConverterConfig();
        assertNotNull(obj);
    }
}