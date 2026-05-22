package org.apache.fineract.portfolio.group.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupGeneralDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GroupGeneralData obj = new GroupGeneralData(1L, 1L);
        assertNotNull(obj);
        obj.getRowIndex();
        obj.getCenterId();
        obj.getActivationDate();
        obj.getOfficeName();
        obj.getId();
        obj.getAccountNo();
        obj.getName();
        obj.getHierarchy();
        obj.isChildGroup();
        obj.getParentId();
    }
}