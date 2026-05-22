package org.apache.fineract.infrastructure.jobs.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CustomJobParameterRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CustomJobParameterRepositoryImpl obj = new CustomJobParameterRepositoryImpl();
        assertNotNull(obj);
    }
}