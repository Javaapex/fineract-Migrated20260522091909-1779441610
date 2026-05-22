package org.apache.fineract.infrastructure.configuration.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class S3CredentialsDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        S3CredentialsData obj = new S3CredentialsData();
        assertNotNull(obj);
    }
}