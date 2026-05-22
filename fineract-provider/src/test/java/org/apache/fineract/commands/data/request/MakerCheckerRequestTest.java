package org.apache.fineract.commands.data.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MakerCheckerRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MakerCheckerRequest obj = new MakerCheckerRequest();
        assertNotNull(obj);
    }
}