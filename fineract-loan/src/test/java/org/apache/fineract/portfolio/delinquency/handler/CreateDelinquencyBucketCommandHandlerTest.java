package org.apache.fineract.portfolio.delinquency.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateDelinquencyBucketCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateDelinquencyBucketCommandHandler obj = new CreateDelinquencyBucketCommandHandler();
        assertNotNull(obj);
    }
}