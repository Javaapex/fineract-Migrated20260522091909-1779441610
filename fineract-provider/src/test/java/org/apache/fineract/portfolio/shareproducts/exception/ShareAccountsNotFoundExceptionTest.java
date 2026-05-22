package org.apache.fineract.portfolio.shareproducts.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountsNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareAccountsNotFoundException obj = new ShareAccountsNotFoundException(null);
        assertNotNull(obj);
    }
}