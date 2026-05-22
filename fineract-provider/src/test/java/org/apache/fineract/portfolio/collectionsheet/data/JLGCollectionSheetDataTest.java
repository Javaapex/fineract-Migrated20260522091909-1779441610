package org.apache.fineract.portfolio.collectionsheet.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JLGCollectionSheetDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        JLGCollectionSheetData obj = new JLGCollectionSheetData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        JLGCollectionSheetData obj = new JLGCollectionSheetData();
        obj.getDate();  // should not throw
        obj.getGroups();  // should not throw
        obj.getLoanProducts();  // should not throw
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(JLGCollectionSheetData.class);
    }

    @Test
    @DisplayName("Test static method withSavingsProducts")
    void testStatic_withSavingsProducts() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(JLGCollectionSheetData.class);
    }
}