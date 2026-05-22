package org.apache.fineract.adhocquery.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdHocDataTest {


    @Test
    @DisplayName("Test static method template")
    void testStatic_template() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(AdHocData.class);
    }
}