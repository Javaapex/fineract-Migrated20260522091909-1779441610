package org.apache.fineract.portfolio.collectionsheet.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JLGCollectionSheetFlatDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JLGCollectionSheetFlatData obj = new JLGCollectionSheetFlatData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getGroupName();
        obj.getGroupId();
        obj.getStaffId();
        obj.getStaffName();
        obj.getLevelId();
        obj.getLevelName();
        obj.getClientName();
        obj.getClientId();
        obj.getLoanId();
        obj.getAccountId();
    }
}