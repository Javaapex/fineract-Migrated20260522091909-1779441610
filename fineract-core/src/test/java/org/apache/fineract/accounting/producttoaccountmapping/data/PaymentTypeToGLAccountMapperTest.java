package org.apache.fineract.accounting.producttoaccountmapping.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentTypeToGLAccountMapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaymentTypeToGLAccountMapper obj = new PaymentTypeToGLAccountMapper();
        assertNotNull(obj);
    }
}