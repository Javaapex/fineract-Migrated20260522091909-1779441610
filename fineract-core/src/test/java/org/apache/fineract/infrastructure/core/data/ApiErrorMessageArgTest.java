package org.apache.fineract.infrastructure.core.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApiErrorMessageArgTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ApiErrorMessageArg obj = new ApiErrorMessageArg(null);
        assertNotNull(obj);
        obj.getValue();
    }
}