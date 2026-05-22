package org.apache.fineract.portfolio.accounts.exceptions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareAccountNotFoundException obj = new ShareAccountNotFoundException(null);
        assertNotNull(obj);
    }
}