package org.apache.fineract.infrastructure.jobs.service.increasedateby1day.increasebusinessdateby1day;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IncreaseBusinessDateBy1DayConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        IncreaseBusinessDateBy1DayConfig obj = new IncreaseBusinessDateBy1DayConfig();
        assertNotNull(obj);
    }
}