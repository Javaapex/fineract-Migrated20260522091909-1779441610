package org.apache.fineract.infrastructure.s3;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AmazonS3ConfigConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AmazonS3ConfigCondition obj = new AmazonS3ConfigCondition();
        assertNotNull(obj);
    }
}