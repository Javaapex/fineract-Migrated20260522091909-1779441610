package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.group;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupsBusinessEventSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GroupsBusinessEventSerializer obj = new GroupsBusinessEventSerializer();
        assertNotNull(obj);
    }
}