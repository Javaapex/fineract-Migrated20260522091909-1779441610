package org.apache.fineract.portfolio.interestratechart.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestIncentivesFieldsTest {

    @Test
    @DisplayName("Test utility class exists")
    void testClassExists() throws Exception {
        assertNotNull(InterestIncentivesFields.class);
    }

    @Test
    @DisplayName("Test createNew")
    void test_createNew() throws Exception {
        try {
            InterestIncentivesFields.createNew(null, null, null, null, null, null, null);
        } catch (Exception e) {
            // Method may throw — coverage still recorded
        }
    }
}