package org.apache.fineract.interoperation.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropWrapperBuilderTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InteropWrapperBuilder obj = new InteropWrapperBuilder();
        assertNotNull(obj);
    }
}