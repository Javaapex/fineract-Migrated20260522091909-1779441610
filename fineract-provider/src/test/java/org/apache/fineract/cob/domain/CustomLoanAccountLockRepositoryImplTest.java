package org.apache.fineract.cob.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CustomLoanAccountLockRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CustomLoanAccountLockRepositoryImpl obj = new CustomLoanAccountLockRepositoryImpl();
        assertNotNull(obj);
    }
}