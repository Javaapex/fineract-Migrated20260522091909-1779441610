package org.apache.fineract.infrastructure.documentmanagement.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ImageDeleteCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ImageDeleteCommand obj = new ImageDeleteCommand();
        assertNotNull(obj);
    }
}