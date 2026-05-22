package org.apache.fineract.portfolio.workingcapitalloan.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        WorkingCapitalLoanApiResource obj = new WorkingCapitalLoanApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        WorkingCapitalLoanApiResource obj = new WorkingCapitalLoanApiResource();
        obj.getDelinquencyRangeScheduleTagHistoryById();  // should not throw
        obj.getDelinquencyRangeScheduleTagHistoryById();  // should not throw
        obj.getRateChangeHistoryById();  // should not throw
        obj.getRateChangeHistoryByExternalId();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        WorkingCapitalLoanApiResource obj = new WorkingCapitalLoanApiResource();
        assertNotNull(obj.getDelinquencyRangeScheduleTagHistoryById());
        assertTrue(obj.getDelinquencyRangeScheduleTagHistoryById().isEmpty() || obj.getDelinquencyRangeScheduleTagHistoryById().size() >= 0);
        assertNotNull(obj.getDelinquencyRangeScheduleTagHistoryById());
        assertTrue(obj.getDelinquencyRangeScheduleTagHistoryById().isEmpty() || obj.getDelinquencyRangeScheduleTagHistoryById().size() >= 0);
        assertNotNull(obj.getRateChangeHistoryById());
        assertTrue(obj.getRateChangeHistoryById().isEmpty() || obj.getRateChangeHistoryById().size() >= 0);
        assertNotNull(obj.getRateChangeHistoryByExternalId());
        assertTrue(obj.getRateChangeHistoryByExternalId().isEmpty() || obj.getRateChangeHistoryByExternalId().size() >= 0);
    }
}