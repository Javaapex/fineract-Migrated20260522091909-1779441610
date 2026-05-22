package org.apache.fineract.command.jdbc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JdbcCommandPropertiesTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JdbcCommandProperties obj = new JdbcCommandProperties();
        assertNotNull(obj);
    }
}