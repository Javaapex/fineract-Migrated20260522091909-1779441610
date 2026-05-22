package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLIMAccountInfoWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GLIMAccountInfoWritePlatformServiceImpl obj = new GLIMAccountInfoWritePlatformServiceImpl();
        assertNotNull(obj);
        obj.setIsAcceptingChild(null);
    }
}