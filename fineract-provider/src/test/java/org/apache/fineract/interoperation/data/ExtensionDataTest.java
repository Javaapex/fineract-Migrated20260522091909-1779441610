package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExtensionDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ExtensionData obj = new ExtensionData("test", "test");
        assertNotNull(obj);
        obj.getKey();
        obj.getValue();
    }
}