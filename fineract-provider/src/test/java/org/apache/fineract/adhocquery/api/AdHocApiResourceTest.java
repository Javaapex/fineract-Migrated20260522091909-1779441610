package org.apache.fineract.adhocquery.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdHocApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AdHocApiResource obj = new AdHocApiResource();
        assertNotNull(obj);
    }
}