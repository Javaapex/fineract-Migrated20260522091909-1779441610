package org.apache.fineract.portfolio.group.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UnassignStaffFromCenterCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UnassignStaffFromCenterCommandHandler obj = new UnassignStaffFromCenterCommandHandler(null);
        assertNotNull(obj);
    }
}