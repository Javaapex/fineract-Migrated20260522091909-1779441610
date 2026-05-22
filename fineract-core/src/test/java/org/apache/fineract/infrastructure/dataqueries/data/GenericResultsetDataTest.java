package org.apache.fineract.infrastructure.dataqueries.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GenericResultsetDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GenericResultsetData obj = new GenericResultsetData(null, null);
        assertNotNull(obj);
        obj.getColumnHeaders();
        obj.getData();
        obj.getColTypeOfColumnNamed();
        obj.hasNoEntries();
        obj.hasEntries();
        obj.hasMoreThanOneEntry();
    }
}