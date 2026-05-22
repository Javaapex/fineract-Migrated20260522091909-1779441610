package org.apache.fineract.portfolio.collectionsheet.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SingleRepaymentCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SingleRepaymentCommand obj = new SingleRepaymentCommand();
        assertNotNull(obj);
    }
}