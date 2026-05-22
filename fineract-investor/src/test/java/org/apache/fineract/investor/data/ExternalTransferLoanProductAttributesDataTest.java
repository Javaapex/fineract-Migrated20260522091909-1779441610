package org.apache.fineract.investor.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalTransferLoanProductAttributesDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalTransferLoanProductAttributesData obj = new ExternalTransferLoanProductAttributesData();
        assertNotNull(obj);
    }
}