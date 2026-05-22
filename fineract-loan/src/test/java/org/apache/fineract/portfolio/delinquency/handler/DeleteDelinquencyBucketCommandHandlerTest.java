package org.apache.fineract.portfolio.delinquency.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteDelinquencyBucketCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DeleteDelinquencyBucketCommandHandler obj = new DeleteDelinquencyBucketCommandHandler();
        assertNotNull(obj);
    }
}