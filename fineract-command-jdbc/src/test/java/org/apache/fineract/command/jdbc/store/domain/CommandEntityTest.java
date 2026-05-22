package org.apache.fineract.command.jdbc.store.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandEntityTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CommandEntity obj = new CommandEntity();
        assertNotNull(obj);
    }
}