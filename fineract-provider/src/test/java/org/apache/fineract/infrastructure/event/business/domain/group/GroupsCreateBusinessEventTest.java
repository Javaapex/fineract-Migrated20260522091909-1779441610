package org.apache.fineract.infrastructure.event.business.domain.group;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupsCreateBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GroupsCreateBusinessEvent obj = new GroupsCreateBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}