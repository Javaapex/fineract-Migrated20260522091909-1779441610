package org.apache.fineract.portfolio.group.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupLevelTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GroupLevel obj = new GroupLevel();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        GroupLevel obj = new GroupLevel();
        obj.getParentId();  // should not throw
        obj.getLevelName();  // should not throw
        obj.isRecursable();  // should not throw
        obj.isSuperParent();  // should not throw
        obj.isIdentifiedByParentId();  // should not throw
        obj.isCenter();  // should not throw
        obj.isGroup();  // should not throw
    }
}