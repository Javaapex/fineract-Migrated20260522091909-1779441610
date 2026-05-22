package org.apache.fineract.infrastructure.entityaccess.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityRelationTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FineractEntityRelation obj = new FineractEntityRelation();
        assertNotNull(obj);
        obj.setFineractEntityToEntityMapping(new java.util.HashSet<>());
        assertEquals(new java.util.HashSet<>(), obj.getFineractEntityToEntityMapping());
    }
}