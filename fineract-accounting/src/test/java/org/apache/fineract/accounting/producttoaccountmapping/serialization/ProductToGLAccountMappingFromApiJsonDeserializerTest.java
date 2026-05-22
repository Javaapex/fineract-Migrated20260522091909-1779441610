package org.apache.fineract.accounting.producttoaccountmapping.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductToGLAccountMappingFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProductToGLAccountMappingFromApiJsonDeserializer obj = new ProductToGLAccountMappingFromApiJsonDeserializer();
        assertNotNull(obj);
    }
}