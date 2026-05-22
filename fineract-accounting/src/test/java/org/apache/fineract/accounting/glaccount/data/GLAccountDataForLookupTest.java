package org.apache.fineract.accounting.glaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountDataForLookupTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GLAccountDataForLookup obj = new GLAccountDataForLookup();
        assertNotNull(obj);
    }
}