package org.apache.fineract.portfolio.shareaccounts.exceptions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IssueableSharesExceededExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        IssueableSharesExceededException obj = new IssueableSharesExceededException();
        assertNotNull(obj);
    }
}