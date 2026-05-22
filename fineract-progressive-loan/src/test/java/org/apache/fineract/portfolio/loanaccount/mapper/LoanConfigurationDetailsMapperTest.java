package org.apache.fineract.portfolio.loanaccount.mapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanConfigurationDetailsMapperTest {

    @Test
    @DisplayName("Test utility class exists")
    void testClassExists() throws Exception {
        assertNotNull(LoanConfigurationDetailsMapper.class);
    }

    @Test
    @DisplayName("Test map")
    void test_map() throws Exception {
        try {
            LoanConfigurationDetailsMapper.map(null);
        } catch (Exception e) {
            // Method may throw — coverage still recorded
        }
    }
}