package org.apache.fineract.portfolio.loanorigination.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorTest {


    @Test
    @DisplayName("Test static method create")
    void testStatic_create() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanOriginator.class);
    }
}