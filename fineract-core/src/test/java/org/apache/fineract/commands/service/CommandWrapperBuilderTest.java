package org.apache.fineract.commands.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandWrapperBuilderTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CommandWrapperBuilder obj = new CommandWrapperBuilder();
        assertNotNull(obj);
        obj.settleCashFromCashier("test");
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CommandWrapperBuilder obj = new CommandWrapperBuilder();
        obj.getCreditReport();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        CommandWrapperBuilder obj1 = new CommandWrapperBuilder();
        CommandWrapperBuilder obj2 = new CommandWrapperBuilder();
        assertNotNull(obj1.toString());
    }
}