package org.apache.fineract.portfolio.collectionsheet.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SaveIndividualCollectionSheetCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SaveIndividualCollectionSheetCommandHandler obj = new SaveIndividualCollectionSheetCommandHandler(null);
        assertNotNull(obj);
    }
}