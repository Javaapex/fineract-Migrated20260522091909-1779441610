package org.apache.fineract.portfolio.search.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdHocQuerySearchConditionsTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AdHocQuerySearchConditions obj = new AdHocQuerySearchConditions(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getLoanStatus();
        obj.getLoanProducts();
        obj.getOffices();
        obj.getLoanDateOption();
        obj.getLoanFromDate();
        obj.getLoanToDate();
        obj.getIncludeOutStandingAmountPercentage();
        obj.getOutStandingAmountPercentageCondition();
        obj.getMinOutStandingAmountPercentage();
        obj.getMaxOutStandingAmountPercentage();
    }
}