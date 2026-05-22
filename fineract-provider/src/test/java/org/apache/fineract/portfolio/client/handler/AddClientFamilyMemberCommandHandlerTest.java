package org.apache.fineract.portfolio.client.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddClientFamilyMemberCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AddClientFamilyMemberCommandHandler obj = new AddClientFamilyMemberCommandHandler(null);
        assertNotNull(obj);
    }
}