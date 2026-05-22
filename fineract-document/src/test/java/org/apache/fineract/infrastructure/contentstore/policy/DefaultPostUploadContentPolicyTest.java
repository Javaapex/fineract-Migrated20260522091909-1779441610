package org.apache.fineract.infrastructure.contentstore.policy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefaultPostUploadContentPolicyTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DefaultPostUploadContentPolicy obj = new DefaultPostUploadContentPolicy();
        assertNotNull(obj);
    }
}