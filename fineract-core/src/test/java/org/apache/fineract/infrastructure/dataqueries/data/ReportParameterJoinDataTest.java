package org.apache.fineract.infrastructure.dataqueries.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportParameterJoinDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ReportParameterJoinData obj = new ReportParameterJoinData();
        assertNotNull(obj);
    }
}