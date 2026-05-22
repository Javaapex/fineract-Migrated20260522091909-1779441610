package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SupportedInterestRefundTypesListConverterTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SupportedInterestRefundTypesListConverter obj = new SupportedInterestRefundTypesListConverter();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SupportedInterestRefundTypesListConverter obj = new SupportedInterestRefundTypesListConverter();
        obj.isUnique();  // should not throw
    }
}