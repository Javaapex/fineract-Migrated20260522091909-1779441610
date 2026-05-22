package org.apache.fineract.portfolio.group.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SaveGroupCollectionSheetCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SaveGroupCollectionSheetCommandHandler obj = new SaveGroupCollectionSheetCommandHandler(null);
        assertNotNull(obj);
    }
}