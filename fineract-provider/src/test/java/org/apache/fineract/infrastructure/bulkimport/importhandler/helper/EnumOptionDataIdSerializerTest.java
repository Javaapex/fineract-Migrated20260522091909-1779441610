package org.apache.fineract.infrastructure.bulkimport.importhandler.helper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EnumOptionDataIdSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EnumOptionDataIdSerializer obj = new EnumOptionDataIdSerializer();
        assertNotNull(obj);
    }
}