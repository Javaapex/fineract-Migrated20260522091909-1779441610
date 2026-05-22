package org.apache.fineract.infrastructure.s3;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AmazonS3ConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AmazonS3Config obj = new AmazonS3Config();
        assertNotNull(obj);
    }
}