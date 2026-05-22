package org.apache.fineract.infrastructure.codes.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CodeValuesApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CodeValuesApiResource obj = new CodeValuesApiResource();
        assertNotNull(obj);
    }
}