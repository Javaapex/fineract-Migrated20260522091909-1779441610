package org.apache.fineract.portfolio.group.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupLevelDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GroupLevelData obj = new GroupLevelData(null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getParentLevelName();
        obj.getChildLevelId();
        obj.getChildLevelName();
        obj.getLevelId();
        obj.getParentLevelId();
        obj.getLevelName();
        obj.isSuperParent();
        obj.isRecursable();
        obj.isCanHaveClients();
    }
}