package org.apache.fineract.command.jdbc.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JdbcCommandAutoConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JdbcCommandAutoConfiguration obj = new JdbcCommandAutoConfiguration();
        assertNotNull(obj);
    }
}