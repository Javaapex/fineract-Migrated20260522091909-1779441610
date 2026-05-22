package org.apache.fineract.portfolio.group.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SaveCenterCollectionSheetCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SaveCenterCollectionSheetCommandHandler obj = new SaveCenterCollectionSheetCommandHandler(null);
        assertNotNull(obj);
    }
}