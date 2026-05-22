package org.apache.fineract.infrastructure.core.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EnumOptionDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EnumOptionData obj = new EnumOptionData(1L, "test", "test");
        assertNotNull(obj);
    }
}