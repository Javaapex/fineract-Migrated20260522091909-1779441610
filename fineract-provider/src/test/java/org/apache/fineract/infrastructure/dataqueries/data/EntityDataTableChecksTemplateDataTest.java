package org.apache.fineract.infrastructure.dataqueries.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EntityDataTableChecksTemplateDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EntityDataTableChecksTemplateData obj = new EntityDataTableChecksTemplateData(null, new java.util.ArrayList<>(), new java.util.ArrayList<>(), new java.util.ArrayList<>(), new java.util.ArrayList<>(), new java.util.ArrayList<>(), null, null);
        assertNotNull(obj);
        obj.hashCode();
    }
}