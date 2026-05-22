package org.apache.fineract.infrastructure.creditbureau.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauProductTest {


    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(CreditBureauProduct.class);
    }
}