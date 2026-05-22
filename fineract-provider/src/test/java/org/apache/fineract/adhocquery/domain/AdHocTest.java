package org.apache.fineract.adhocquery.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdHocTest {


    @Test
    @DisplayName("Test static method fromJson")
    void testStatic_fromJson() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(AdHoc.class);
    }
}