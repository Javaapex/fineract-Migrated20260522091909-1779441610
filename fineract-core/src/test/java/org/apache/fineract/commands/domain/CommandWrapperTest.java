package org.apache.fineract.commands.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CommandWrapper obj = new CommandWrapper(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.isCreate();
        obj.isCreateDatatable();
        obj.isDeleteDatatable();
        obj.isUpdateDatatable();
        obj.isDatatableResource();
        obj.isDeleteOneToOne();
        obj.isDeleteMultiple();
        obj.isUpdateOneToOne();
        obj.isUpdateMultiple();
        obj.isRegisterDatatable();
    }
}