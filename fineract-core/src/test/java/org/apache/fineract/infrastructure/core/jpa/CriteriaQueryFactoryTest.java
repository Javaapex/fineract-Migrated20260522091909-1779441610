package org.apache.fineract.infrastructure.core.jpa;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CriteriaQueryFactoryTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CriteriaQueryFactory obj = new CriteriaQueryFactory();
        assertNotNull(obj);
    }
}