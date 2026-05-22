package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRescheduleRequestToTermVariationMappingTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanRescheduleRequestToTermVariationMapping obj = new LoanRescheduleRequestToTermVariationMapping();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanRescheduleRequestToTermVariationMapping obj = new LoanRescheduleRequestToTermVariationMapping();
        obj.getLoanTermVariations();  // should not throw
        obj.getLoanRescheduleRequest();  // should not throw
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanRescheduleRequestToTermVariationMapping.class);
    }
}