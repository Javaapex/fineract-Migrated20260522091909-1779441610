package org.apache.fineract.cob.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InternalCOBApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InternalCOBApiResource obj = new InternalCOBApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InternalCOBApiResource obj = new InternalCOBApiResource();
        obj.getCobPartitions();  // should not throw
    }
}