package org.apache.fineract.infrastructure.configuration.async;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CustomAsyncExceptionHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CustomAsyncExceptionHandler obj = new CustomAsyncExceptionHandler();
        assertNotNull(obj);
    }
}