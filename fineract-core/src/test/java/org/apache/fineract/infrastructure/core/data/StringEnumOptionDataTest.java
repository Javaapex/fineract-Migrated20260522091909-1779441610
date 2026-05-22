package org.apache.fineract.infrastructure.core.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StringEnumOptionDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        StringEnumOptionData obj = new StringEnumOptionData("test", "test", "test");
        assertNotNull(obj);
    }
}