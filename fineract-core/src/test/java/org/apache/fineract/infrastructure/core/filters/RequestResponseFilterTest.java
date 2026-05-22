package org.apache.fineract.infrastructure.core.filters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RequestResponseFilterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RequestResponseFilter obj = new RequestResponseFilter();
        assertNotNull(obj);
    }
}