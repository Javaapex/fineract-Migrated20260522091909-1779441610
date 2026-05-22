package org.apache.fineract.command.jdbc.store.mapping;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandJsonMapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CommandJsonMapper obj = new CommandJsonMapper();
        assertNotNull(obj);
    }
}