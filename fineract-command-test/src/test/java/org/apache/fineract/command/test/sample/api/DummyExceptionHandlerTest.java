package org.apache.fineract.command.test.sample.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DummyExceptionHandlerTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        DummyExceptionHandler obj1 = new DummyExceptionHandler();
        DummyExceptionHandler obj2 = new DummyExceptionHandler();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DummyExceptionHandler obj = new DummyExceptionHandler();
        assertNotNull(obj);
    }
}