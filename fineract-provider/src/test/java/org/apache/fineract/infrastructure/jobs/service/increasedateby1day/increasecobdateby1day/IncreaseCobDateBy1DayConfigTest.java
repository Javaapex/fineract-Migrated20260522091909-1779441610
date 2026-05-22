package org.apache.fineract.infrastructure.jobs.service.increasedateby1day.increasecobdateby1day;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IncreaseCobDateBy1DayConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        IncreaseCobDateBy1DayConfig obj = new IncreaseCobDateBy1DayConfig();
        assertNotNull(obj);
    }
}