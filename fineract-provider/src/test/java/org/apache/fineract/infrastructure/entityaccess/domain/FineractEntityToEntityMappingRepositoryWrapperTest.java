package org.apache.fineract.infrastructure.entityaccess.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityToEntityMappingRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FineractEntityToEntityMappingRepositoryWrapper obj = new FineractEntityToEntityMappingRepositoryWrapper(null);
        assertNotNull(obj);
    }
}