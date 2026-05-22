package org.apache.fineract.portfolio.collectionsheet.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateCollectionSheetCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateCollectionSheetCommandHandler obj = new UpdateCollectionSheetCommandHandler(null);
        assertNotNull(obj);
    }
}