package org.apache.fineract.portfolio.delinquency.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateDelinquencyRangeCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateDelinquencyRangeCommandHandler obj = new UpdateDelinquencyRangeCommandHandler();
        assertNotNull(obj);
    }
}