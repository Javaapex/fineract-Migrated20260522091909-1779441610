package org.apache.fineract.commands.configuration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RetryConfigurationAssemblerTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(RetryConfigurationAssembler.class);
        assertNotNull(RetryConfigurationAssembler.EXECUTE_COMMAND);
        assertNotNull(RetryConfigurationAssembler.BATCH_RETRY);
        assertNotNull(RetryConfigurationAssembler.COMMAND_RESULT_PERSISTENCE);
        assertNotNull(RetryConfigurationAssembler.LAST_EXECUTION_EXCEPTION_KEY);
    }
}