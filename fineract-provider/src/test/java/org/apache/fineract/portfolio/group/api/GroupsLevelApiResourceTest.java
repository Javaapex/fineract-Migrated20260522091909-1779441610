package org.apache.fineract.portfolio.group.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupsLevelApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GroupsLevelApiResource obj = new GroupsLevelApiResource();
        assertNotNull(obj);
    }
}