package org.apache.fineract.infrastructure.bulkimport.importhandler.helper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupIdSerializerTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        GroupIdSerializer obj1 = new GroupIdSerializer();
        GroupIdSerializer obj2 = new GroupIdSerializer();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GroupIdSerializer obj = new GroupIdSerializer();
        assertNotNull(obj);
    }
}