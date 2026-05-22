package org.apache.fineract.portfolio.interestpauses.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestPauseResponseDtoTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InterestPauseResponseDto obj = new InterestPauseResponseDto();
        assertNotNull(obj);
    }
}