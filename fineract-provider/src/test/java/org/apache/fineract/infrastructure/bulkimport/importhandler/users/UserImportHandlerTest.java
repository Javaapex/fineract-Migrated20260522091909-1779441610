package org.apache.fineract.infrastructure.bulkimport.importhandler.users;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UserImportHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UserImportHandler obj = new UserImportHandler(null);
        assertNotNull(obj);
    }
}