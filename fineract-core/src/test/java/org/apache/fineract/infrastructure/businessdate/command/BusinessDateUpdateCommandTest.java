package org.apache.fineract.infrastructure.businessdate.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessDateUpdateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BusinessDateUpdateCommand obj = new BusinessDateUpdateCommand();
        assertNotNull(obj);
    }
}