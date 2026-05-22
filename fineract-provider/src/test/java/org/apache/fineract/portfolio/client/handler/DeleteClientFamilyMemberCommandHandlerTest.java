package org.apache.fineract.portfolio.client.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteClientFamilyMemberCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteClientFamilyMemberCommandHandler obj = new DeleteClientFamilyMemberCommandHandler(null);
        assertNotNull(obj);
    }
}