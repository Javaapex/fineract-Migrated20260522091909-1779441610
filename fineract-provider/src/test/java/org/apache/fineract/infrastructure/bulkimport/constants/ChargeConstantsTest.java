package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ChargeConstants.class);
        assertNotNull(ChargeConstants.CHARGE_NAME_COL);
        assertNotNull(ChargeConstants.CHARGE_AMOUNT_COL);
        assertNotNull(ChargeConstants.CHARGE_CALCULATION_TYPE_COL);
        assertNotNull(ChargeConstants.CHARGE_DUE_DATE_COL);
        assertNotNull(ChargeConstants.CHARGE_TIME_TYPE_COL);
    }
}