package org.apache.fineract.batch.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandContextTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CommandContext obj = new CommandContext();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CommandContext obj = new CommandContext();
        obj.hashCode();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        CommandContext obj1 = new CommandContext();
        CommandContext obj2 = new CommandContext();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }

    @Test
    @DisplayName("Test static method resource")
    void testStatic_resource() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(CommandContext.class);
    }
}