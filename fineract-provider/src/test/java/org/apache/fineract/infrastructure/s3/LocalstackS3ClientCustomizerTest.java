package org.apache.fineract.infrastructure.s3;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LocalstackS3ClientCustomizerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LocalstackS3ClientCustomizer obj = new LocalstackS3ClientCustomizer();
        assertNotNull(obj);
    }
}