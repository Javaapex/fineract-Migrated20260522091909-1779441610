package org.apache.fineract.portfolio.delinquency.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateDelinquencyBucketCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateDelinquencyBucketCommandHandler obj = new UpdateDelinquencyBucketCommandHandler();
        assertNotNull(obj);
    }
}