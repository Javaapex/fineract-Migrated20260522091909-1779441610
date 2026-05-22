package org.apache.fineract.adhocquery.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdHocRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AdHocRequest obj = new AdHocRequest();
        assertNotNull(obj);
    }
}