package org.apache.fineract.portfolio.repaymentwithpostdatedchecks.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PostDatedCheckNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PostDatedCheckNotFoundException obj = new PostDatedCheckNotFoundException(null);
        assertNotNull(obj);
    }
}