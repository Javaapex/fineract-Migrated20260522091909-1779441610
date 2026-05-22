package org.apache.fineract.infrastructure.bulkimport.importhandler.helper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DateSerializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DateSerializer obj = new DateSerializer("test", "test");
        assertNotNull(obj);
    }
}