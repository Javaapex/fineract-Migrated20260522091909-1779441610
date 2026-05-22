package org.apache.fineract.infrastructure.core.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApiRequestParameterHelperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ApiRequestParameterHelper obj = new ApiRequestParameterHelper();
        assertNotNull(obj);
    }
}