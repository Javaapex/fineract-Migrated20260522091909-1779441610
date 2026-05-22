package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositProductAssemblerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DepositProductAssembler obj = new DepositProductAssembler(null, null, null);
        assertNotNull(obj);
    }
}